#!/usr/bin/env python3
"""Generate fake SDK modules used as real cold-start class-loading / CPU work."""

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SDK_ROOT = ROOT / "app/src/main/java/com/example/baselineprofiledemo/sdk"
PROFILE_PATH = ROOT / "app/src/main/baseline-prof.txt"
BOOTSTRAP_PATH = SDK_ROOT / "FakeSdkBootstrap.kt"
CLASS_INDEX_PATH = SDK_ROOT / "StartupClassIndex.kt"

MODULES = [
    ("analytics", "Analytics"),
    ("crash", "Crash"),
    ("config", "Config"),
    ("network", "Network"),
    ("cache", "Cache"),
    ("flags", "Flags"),
    ("image", "Image"),
    ("logging", "Logging"),
    ("auth", "Auth"),
    ("push", "Push"),
    ("ads", "Ads"),
    ("payment", "Payment"),
    ("location", "Location"),
    ("experiment", "Experiment"),
    ("storage", "Storage"),
    ("metrics", "Metrics"),
    ("privacy", "Privacy"),
    ("search", "Search"),
    ("download", "Download"),
    ("upload", "Upload"),
    ("sync", "Sync"),
    ("notify", "Notify"),
    ("session", "Session"),
    ("profile", "Profile"),
    ("feed", "Feed"),
    ("chat", "Chat"),
    ("media", "Media"),
    ("share", "Share"),
    ("review", "Review"),
    ("wallet", "Wallet"),
    ("risk", "Risk"),
    ("device", "Device"),
    ("trace", "Trace"),
    ("abtest", "Abtest"),
    ("deeplink", "Deeplink"),
    ("update", "Update"),
    ("badge", "Badge"),
    ("theme", "Theme"),
]


CLASS_SUFFIXES = [
    "Sdk",
    "Parser",
    "Cache",
    "Hasher",
    "Index",
    "Validator",
    "Worker",
    "Codec",
    "Registry",
    "Config",
    "Record",
]


def write(path: Path, content: str) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(content, encoding="utf-8")


def module_sources(pkg: str, name: str) -> dict[str, str]:
    prefix = f"com.example.baselineprofiledemo.sdk.{pkg}"
    salt = abs(hash(pkg)) % 97
    return {
        f"{name}Record.kt": f"""package {prefix}

data class {name}Record(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
""",
        f"{name}Config.kt": f"""package {prefix}

data class {name}Config(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
""",
        f"{name}Parser.kt": f"""package {prefix}

import com.example.baselineprofiledemo.sdk.PayloadEngine

class {name}Parser {{
    fun parse(payload: String): List<{name}Record> {{
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map {{ row ->
            {name}Record(
                id = row.id,
                name = "{pkg}-" + row.name,
                score = row.score xor {salt},
                tags = row.tags + "{pkg}",
            )
        }}
    }}

    fun scramble(seed: Int): Int {{
        var acc = seed xor {salt}
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) {{ i ->
            acc = acc xor (i * 31 + {salt})
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }}
        return acc
    }}
}}
""",
        f"{name}Cache.kt": f"""package {prefix}

class {name}Cache {{
    private val store = LinkedHashMap<Int, {name}Record>()

    fun putAll(records: List<{name}Record>) {{
        records.forEach {{ record -> store[record.id] = record }}
    }}

    fun snapshotSorted(): List<{name}Record> {{
        return store.values.sortedWith(compareBy({{ it.score }}, {{ it.name }}, {{ it.id }}))
    }}

    fun size(): Int = store.size
}}
""",
        f"{name}Hasher.kt": f"""package {prefix}

class {name}Hasher {{
    fun checksum(records: List<{name}Record>, rounds: Int): Long {{
        var acc = {abs(hash(name)) % 10_000}L
        acc = acc xor uniqueMix(records.size + rounds)
        records.take(8).forEach {{ record ->
            acc = acc xor record.score.toLong() xor record.id.toLong()
        }}
        return acc
    }}

    fun uniqueMix(seed: Int): Long {{
        var acc = seed.toLong() xor {abs(hash(name)) % 10_000}L
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) {{ i ->
            acc = acc xor (i.toLong() * 31L + {salt})
            acc *= 0x100000001B3L
            acc = acc xor (acc ushr 33)
        }}
        return acc
    }}
}}
""",
        f"{name}Index.kt": f"""package {prefix}

class {name}Index {{
    fun build(records: List<{name}Record>): Map<String, List<{name}Record>> {{
        val index = HashMap<String, MutableList<{name}Record>>()
        records.forEach {{ record ->
            record.tags.forEach {{ tag ->
                index.getOrPut(tag) {{ mutableListOf() }}.add(record)
            }}
        }}
        return index.mapValues {{ (_, value) -> value.sortedBy {{ it.id }} }}
    }}
}}
""",
        f"{name}Validator.kt": f"""package {prefix}

class {name}Validator {{
    fun validate(config: {name}Config, records: List<{name}Record>): Int {{
        var issues = 0
        if (!config.enabled) issues += 1
        if (config.batchSize <= 0) issues += 2
        records.forEach {{ record ->
            if (record.name.isBlank()) issues += 1
            if (record.tags.isEmpty()) issues += 1
            if (record.score < 0) issues += 1
        }}
        scramble(issues + records.size)
        return issues
    }}

    fun scramble(seed: Int): Int {{
        var acc = seed + {salt}
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) {{ i ->
            acc = acc xor (i * 13 + {salt})
            acc = acc * 214013 + 2531011
            acc = acc xor (acc ushr 11)
        }}
        return acc
    }}
}}
""",
        f"{name}Codec.kt": f"""package {prefix}

class {name}Codec {{
    fun encode(records: List<{name}Record>): String {{
        val builder = StringBuilder(records.size * 24)
        records.forEach {{ record ->
            builder.append(record.id).append(':').append(record.name)
            builder.append(':').append(record.score).append('|')
        }}
        return builder.toString()
    }}

    fun fingerprint(encoded: String): Int {{
        var hash = {salt}
        encoded.forEach {{ ch ->
            hash = hash * 31 + ch.code
        }}
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) {{ i ->
            hash = hash xor (i * 17 + {salt})
            hash = hash * 1103515245 + 12345
        }}
        return hash
    }}
}}
""",
        f"{name}Registry.kt": f"""package {prefix}

class {name}Registry {{
    private val names = LinkedHashSet<String>()

    fun register(records: List<{name}Record>) {{
        records.forEach {{ names.add(it.name) }}
    }}

    fun sortedNames(): List<String> = names.sorted()

    fun size(): Int = names.size
}}
""",
        f"{name}Worker.kt": f"""package {prefix}

class {name}Worker {{
    fun run(records: List<{name}Record>, rounds: Int): Long {{
        val codec = {name}Codec()
        val registry = {name}Registry()
        registry.register(records)
        val encoded = codec.encode(records)
        val fingerprint = codec.fingerprint(encoded)
        val names = registry.sortedNames()
        var acc = fingerprint.toLong() xor registry.size().toLong()
        acc = acc xor uniqueMix(rounds + names.size)
        names.take(12).forEachIndexed {{ index, value ->
            acc = acc xor value.length.toLong() xor index.toLong()
        }}
        return acc
    }}

    fun uniqueMix(seed: Int): Long {{
        var acc = seed.toLong() * 31L + {salt}
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) {{ i ->
            acc = acc xor (i.toLong() + {salt})
            acc *= -0x61c8864680b583ebL
            acc = acc xor (acc ushr 29)
        }}
        return acc
    }}
}}
""",
        f"{name}Sdk.kt": f"""package {prefix}

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class {name}Sdk {{
    fun init(sharedPayload: String): ModuleResult {{
        val config = {name}Config(
            moduleName = "{pkg}",
            endpoint = "https://example.invalid/{pkg}",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = {name}Parser()
        val cache = {name}Cache()
        val hasher = {name}Hasher()
        val index = {name}Index()
        val validator = {name}Validator()
        val worker = {name}Worker()

        val records = parser.parse(sharedPayload)
        cache.putAll(records)
        val sorted = cache.snapshotSorted()
        val builtIndex = index.build(sorted)
        val issues = validator.validate(config, sorted)
        val checksum = hasher.checksum(sorted, StartupWorkConfig.HASH_ROUNDS) xor
            worker.run(sorted, StartupWorkConfig.HASH_ROUNDS) xor
            (builtIndex.size + issues).toLong()

        return ModuleResult(
            name = config.moduleName,
            checksum = checksum,
            itemCount = cache.size(),
        )
    }}
}}
""",
    }


def class_index_source() -> str:
    lines = [
        "package com.example.baselineprofiledemo.sdk",
        "",
        "/** Loads every fake SDK class so cold start pays real class-verification cost. */",
        "object StartupClassIndex {",
        "    val CLASS_NAMES: Array<String> = arrayOf(",
    ]
    for pkg, name in MODULES:
        for suffix in CLASS_SUFFIXES:
            lines.append(
                f'        "com.example.baselineprofiledemo.sdk.{pkg}.{name}{suffix}",'
            )
    lines.extend(
        [
            "    )",
            "",
            "    fun loadAll(): Int {",
            "        var loaded = 0",
            "        CLASS_NAMES.forEach { name ->",
            "            Class.forName(name)",
            "            loaded += 1",
            "        }",
            "        return loaded",
            "    }",
            "}",
            "",
        ]
    )
    return "\n".join(lines)


def bootstrap_source() -> str:
    imports = "\n".join(
        f"import com.example.baselineprofiledemo.sdk.{pkg}.{name}Sdk"
        for pkg, name in MODULES
    )
    inits = "\n".join(f"            {name}Sdk().init(payload)," for _, name in MODULES)
    return f"""package com.example.baselineprofiledemo.sdk

import android.content.Context
import android.os.SystemClock
{imports}

/**
 * Simulates a production Application.onCreate() that eagerly starts many SDKs.
 * Each initializer loads its own classes and runs parse / hash / sort work.
 */
object FakeSdkBootstrap {{

    @Volatile
    var lastReport: SdkInitReport? = null
        private set

    fun initializeAll(context: Context): SdkInitReport {{
        val started = SystemClock.elapsedRealtime()
        StartupClassIndex.loadAll()
        val payload = loadPayload(context)
        val modules = listOf(
{inits}
        )
        var checksum = 0L
        modules.forEach {{ checksum = checksum xor it.checksum }}
        val report = SdkInitReport(
            modules = modules,
            totalChecksum = checksum,
            elapsedMs = SystemClock.elapsedRealtime() - started,
        )
        lastReport = report
        return report
    }}

    private fun loadPayload(context: Context): String {{
        return try {{
            context.assets.open("startup_payload.txt").bufferedReader().use {{ it.readText() }}
        }} catch (_: Exception) {{
            PayloadEngine.buildPayload(StartupWorkConfig.PAYLOAD_ITEMS)
        }}
    }}
}}
"""


def profile_lines() -> list[str]:
    # Class rules cannot carry H/S/P flags; method rules can.
    lines = [
        "Lcom/example/baselineprofiledemo/DemoApplication;",
        "HSPLcom/example/baselineprofiledemo/DemoApplication;-><init>()V",
        "HSPLcom/example/baselineprofiledemo/DemoApplication;->onCreate()V",
        "Lcom/example/baselineprofiledemo/MainActivity;",
        "HSPLcom/example/baselineprofiledemo/MainActivity;-><init>()V",
        "HSPLcom/example/baselineprofiledemo/MainActivity;->onCreate(Landroid/os/Bundle;)V",
        "Lcom/example/baselineprofiledemo/StartupTrace;",
        "Lcom/example/baselineprofiledemo/sdk/FakeSdkBootstrap;",
        "HSPLcom/example/baselineprofiledemo/sdk/FakeSdkBootstrap;->initializeAll(Landroid/content/Context;)Lcom/example/baselineprofiledemo/sdk/SdkInitReport;",
        "Lcom/example/baselineprofiledemo/sdk/StartupClassIndex;",
        "HSPLcom/example/baselineprofiledemo/sdk/StartupClassIndex;->loadAll()I",
        "Lcom/example/baselineprofiledemo/sdk/PayloadEngine;",
        "HSPLcom/example/baselineprofiledemo/sdk/PayloadEngine;->parseRecords(Ljava/lang/String;)Ljava/util/List;",
        "HSPLcom/example/baselineprofiledemo/sdk/PayloadEngine;->mix(Ljava/lang/String;II)J",
        "HSPLcom/example/baselineprofiledemo/sdk/PayloadEngine;->buildPayload(I)Ljava/lang/String;",
        "Lcom/example/baselineprofiledemo/sdk/StartupWorkConfig;",
        "Lcom/example/baselineprofiledemo/sdk/ModuleResult;",
        "Lcom/example/baselineprofiledemo/sdk/SdkInitReport;",
        "Lcom/example/baselineprofiledemo/sdk/ParsedRow;",
    ]
    for pkg, name in MODULES:
        base = f"Lcom/example/baselineprofiledemo/sdk/{pkg}/{name}"
        lines.extend(
            [
                f"{base}Sdk;",
                f"HSP{base}Sdk;-><init>()V",
                f"HSP{base}Sdk;->init(Ljava/lang/String;)Lcom/example/baselineprofiledemo/sdk/ModuleResult;",
                f"{base}Parser;",
                f"HSP{base}Parser;-><init>()V",
                f"HSP{base}Parser;->parse(Ljava/lang/String;)Ljava/util/List;",
                f"HSP{base}Parser;->scramble(I)I",
                f"{base}Cache;",
                f"HSP{base}Cache;-><init>()V",
                f"HSP{base}Cache;->putAll(Ljava/util/List;)V",
                f"HSP{base}Cache;->snapshotSorted()Ljava/util/List;",
                f"{base}Hasher;",
                f"HSP{base}Hasher;-><init>()V",
                f"HSP{base}Hasher;->checksum(Ljava/util/List;I)J",
                f"HSP{base}Hasher;->uniqueMix(I)J",
                f"{base}Index;",
                f"HSP{base}Index;-><init>()V",
                f"HSP{base}Index;->build(Ljava/util/List;)Ljava/util/Map;",
                f"{base}Validator;",
                f"HSP{base}Validator;-><init>()V",
                f"HSP{base}Validator;->validate(L{base[1:]}Config;Ljava/util/List;)I",
                f"HSP{base}Validator;->scramble(I)I",
                f"{base}Worker;",
                f"HSP{base}Worker;-><init>()V",
                f"HSP{base}Worker;->run(Ljava/util/List;I)J",
                f"HSP{base}Worker;->uniqueMix(I)J",
                f"{base}Codec;",
                f"HSP{base}Codec;-><init>()V",
                f"HSP{base}Codec;->encode(Ljava/util/List;)Ljava/lang/String;",
                f"HSP{base}Codec;->fingerprint(Ljava/lang/String;)I",
                f"{base}Registry;",
                f"HSP{base}Registry;-><init>()V",
                f"HSP{base}Registry;->register(Ljava/util/List;)V",
                f"HSP{base}Registry;->sortedNames()Ljava/util/List;",
                f"{base}Config;",
                f"{base}Record;",
            ]
        )
    return lines


def main() -> None:
    if SDK_ROOT.exists():
        for child in list(SDK_ROOT.iterdir()):
            if child.is_dir():
                for nested in child.rglob("*"):
                    if nested.is_file():
                        nested.unlink()
                child.rmdir()
    SDK_ROOT.mkdir(parents=True, exist_ok=True)

    for pkg, name in MODULES:
        sources = module_sources(pkg, name)
        for filename, content in sources.items():
            write(SDK_ROOT / pkg / filename, content)

    write(CLASS_INDEX_PATH, class_index_source())
    write(BOOTSTRAP_PATH, bootstrap_source())
    PROFILE_PATH.write_text("\n".join(profile_lines()) + "\n", encoding="utf-8")
    print(f"generated {len(MODULES)} SDK modules into {SDK_ROOT}")
    print(f"wrote {PROFILE_PATH}")


if __name__ == "__main__":
    main()
