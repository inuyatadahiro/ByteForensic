# TKoyu Toolbox v2.4.0 — 类目录 / 职责索引

> 由 APK 反编译产物自动提取。函数名、参数名来自 Kotlin `@Metadata.d2` 符号表（原始命名，未混淆）。
> 中文串取自代码里的字符串常量，通常能直接看出这个类在干什么。

| 类 | 行数 | 关键函数 | 代码里的中文线索 |
|---|---|---|---|
| `engine/TextForensics.java` | 3662 | VOWELS, EN_FREQ, BAD_BIGRAMS, GOOD_BIGRAMS, HEAD_TOP, TAIL_TOP, DELIMITERS, SHORT_TEXT_LEN, MIN_CAESAR_CORR, SHORT_MIN_WORD_SCORE, COMMON_WORDS, CODE_WORDS, analyze, text … | 你好 / 世界 / 我们 / 你们 |
| `MainActivityKt.java` | 2233 | AppRoot, HomeScreen, onUnlock, TerminalSpinner, text, color, monoFont, fontSize, toTerminalColor, ForensicTerminalScreen, tkrxUnlocked, writeExport, ctx, name … | TKRX 加密导出已解锁：密钥将在导出时随机生成并复制到剪贴板，请妥善保存 / 输出中... / 正在加载特征库... / 初始化 |
| `engine/VisibleWatermarkDetector.java` | 2094 | WORK_W, WIN_W, WIN_H, SCALES, COARSE_STEP, FINE_RADIUS, ENGINES, thresholdFor, templateCount, looksLikeImage, head, templateCache, loadTemplate, context … | 豆包AI生成 / 即梦AI |
| `MediaCaptureEngine.java` | 1833 | resolve, shareLink, detectPlatform, link, TIMEOUT, fetchHtml, desktop, UA_DESKTOP, openConnection, url, detectCharset, contentType, isPrivateHost, parseDouyin … | 抖音 / 快手 / B站 / 微博 |
| `MediaCaptureScreenKt.java` | 1707 | MediaCaptureScreen, declareSections, DeclareDialog, onCancel, onConfirm, onOpenSection, DeclareSectionDialog, key, onBack, greetingText, MediaPreviewDialog, medias, onDismiss, onSave … | 无法打开文件，请到所选文件夹中查看。 / ByteForensic 诊断 / ⚠ 警告 / 媒体捕获Pro？ |
| `engine/ReportPackager.java` | 1669 | MAGIC, getMAGIC, CIPHER_MAGIC, getCIPHER_MAGIC, HEADER_PREFIX, TXT_HEADER_PREFIX, TXT_BODY_SEP, TAIL_TAG, pack, reportText, analysisJson, sampleSha256, chainTime, generatorVersion … | [路径已隐藏] / AES-256 需要 32 字节密钥（当前 / .tkrx 容器不完整（ / 字节） |
| `engine/ReportFormatter.java` | 1476 | BRIEF_EVIDENCE, CURVE_COLS, format, mode, renderBoundaryMap, out, brief, renderBefIntegrity, broken, renderAgst, renderXorDiff, fmt2, hexToBytes, hex … | 正逆向交叉验证通过 / 交叉验证未通过 / ▸ 加密边界: 偏移 / 进入高熵区（ |
| `engine/ForensicEngine.java` | 1275 | analyze, sample, visible, looksLikeDescription, name, looksLikePlaceholder, looksLikePlaceholder$app, visibleEvidence, pseudoFormat, ent, tier, verifyStructure, format, confidenceCeiling … | 未知格式 / %.2f，阈值 %.2f） / 画面右下角匹配到「 / 」可见水印（模板匹配相关度 |
| `engine/library/TextCryptoLibrary.java` | 1257 | encodings, getEncodings, ciphers, getCiphers, hashes, getHashes, charsets, getCharsets, unicodeBlocks, getUnicodeBlocks, confusables, getConfusables, mojibakePatterns, getMojibakePatterns … |  |
| `DouyinWebResolver.java` | 879 | TIMEOUT_MS, SETTLE_MS, mainHandler, EXTRACT_JS, fetchApiJs, awemeId, HOOK_JS, ROUTER_JS, value, lastDiag, getLastDiag, MIN_VIDEO_AREA, resolve, context … | 正在嗅探分享页 · 定位作品… / 抖音解析超时（30s），请检查网络后重试。 / 抖音视频 / 抖音视频.mp4 |
| `ComposableSingletons$MediaCaptureScreenKt.java` | 864 |  | ByteForensic V2.1.0 · 媒体捕获 Pro V1.5.0 / 媒体捕获 V1.5.0 / 监测模块已加载 · 白名单已配备 · 待用户权限授予 / 是否确定启用媒体捕获Pro |
| `engine/PinyinVigenere.java` | 823 | SM_YP, ZERO_FINALS, Y_SPECIAL, W_SPECIAL, YU_SPECIAL, EMPTY_I, syllables, getSyllables, syllables$delegate, PINYIN_FREQ, PINYIN_WORDS, column, cipher, caesarDec … | 置信度不足 / 完全命中 / 部分命中 |
| `engine/CryptoAnalyzer.java` | 758 | analyze, head, entropyBytes, hints, analyzeZip, analyzePdf, analyzeRar5, analyzeRar4, analyzeLuks, analyzeLuks2, rule, jsonString, json, key … | OpenPGP 容器（对称加密包解析属后续版本） / 7z 容器（头部加密检测需解析 StartHeader，后续版本） / 压缩方法 99 + extra field 0x9901 强度字节= / 压缩方法 99（WinZip AES），extra 未完整解析 |
| `engine/agst/AgstCore.java` | 631 | AES_BLOCK, DEFAULT_MAX_K, DEFAULT_MAX_BLOCKS, PERIODIC_THRESHOLD, HEADER_CAP, probeMode, size, fingerprint, block, scanBlocks, input, blockSize, maxBlocks, lagAutocorr … | 观测周期 / 块）。按混叠定律 lcm(P,16)= / ，真实周期 P 是 / 的因子 |
| `engine/ZipRecovery.java` | 630 | CRC_TABLE, crcUpdate, crc, detectPseudo, localFlag, centralFlag, method, csize, usize, encryptedData, tryInflate, data, repairPseudo, original … | 未声称加密 / local 标志位 bit0=1（声称加密） / ，但中央目录标志位 bit0= / （不一致） |
| `engine/library/SyntaxLibrary.java` | 616 | sigs, getSigs, families, getFamilies, lexicon, getLexicon, sigById, familyById, lexiconById, loadSigs, yamlText, loadFamilies, loadLexicon, byId … | 权重 / 需共现 / 条 / 有排除 |
| `engine/Sampler.java` | 588 | HEAD_SIZE, TAIL_SIZE, BLOCK_SIZE, BLOCK_COUNT, CURVE_SEGMENTS, CURVE_SEG_SIZE, HASH_FULL_MAX, MAX_CENTRAL_DIR, sample, context, uri, displayName, readCentralDir, size … |  |
| `engine/yaml/MiniYaml.java` | 583 | parse, text, countIndent, buildNode, lines, index, parentIndent, buildSequence, isMappingLine, buildMapping, isSequenceItem, findKeyEnd, stripComment, unescapeDouble … |  |
| `engine/ArchiveTriage.java` | 568 | ZIP_LOCAL_SIG, ZIP_CENTRAL_SIG, AES_EXTRA_ID, triageZip, head, centralDir, fileName, u16, off, u32, parseZipLocalHeader, parseZipCentralFirst, scanAesExtra, start … | 无加密 / 可直接打开（不设防） / 算法可攻（需专用工具） / 依赖口令强度（字典/掩码） |
| `engine/ForensicTextProbe.java` | 527 | MAX_SCAN, ZALGO_RUN, MAX_SAMPLE, CONTEXT_PAD, RTL_MAIN_PERCENT, NORMAL_IN_TEXT, probe, text, lib, probeName, name, nameAlertVars, occ, fileName … | 极高 / （该码点未被 Unicode 分配） / 阿拉伯语系 / 希伯来语系 |
| `engine/IvReuseDetector.java` | 470 | RANDOM_IC, REUSE_IC_THRESHOLD, SEGMENT_SIZE, MAP_BLOCKS, compare, aSize, bSize, analyze, xor, headA, headB, indexOfCoincidence, data, from … | 样本过短（ / B），不足以做统计判定。 / 明文相同 / 段（ |
| `engine/library/LibraryLoader.java` | 468 | value, formats, getFormats, provenance, getProvenance, cryptoHints, getCryptoHints, registry, getRegistry, aiProvenance, getAiProvenance, textCrypto, getTextCrypto, knowledge … |  |
| `engine/MaldocAnalyzer.java` | 440 | getId, PDF_MAGIC, OLE_MAGIC, PDF_TOKEN_SIGNAL, JS_TOKEN, DOC_EXTS, coveredIds, analyze, ctx, dict, pdfSignals, head, tail, out … | OLE 目录含 VBA 工程流（ / ）——文档带宏 / VBA 工程模块名含执行/下载/注入类关键词： / OLE 目录含嵌入对象流（Ole10Native）——内嵌第二阶段载荷载体 |
| `engine/library/AiProvenanceLibrary.java` | 429 | methods, getMethods, limits, getLimits, generators, getGenerators, removals, getRemovals, hitWording, getHitWording, setHitWording, missWording, getMissWording, setMissWording … |  |
| `engine/library/RegistryLibrary.java` | 405 | byKey, byNameNorm, byExt, value, size, getSize, load, yamlText, lookup, key, name, lookupByExt, ext, contentVerified … |  |
| `engine/TextProbe.java` | 385 | PRINTABLE_MIN, ENTROPY_MAX, PROBE_BYTES, probe, data, entropy, classify, text, looksLikeDelimited, lines, printableRatio, fmt2, pct, Verdict … | 空样本 / 样本含 / 个 NUL 字节，是二进制数据 / 可打印字节占比 |
| `engine/SyntaxScorer.java` | 374 | MARGIN, MIN_SCORE, TEXT_WINDOW, MAX_EVIDENCE, regexCache, badPatterns, score, text, lib, badPatternCount, badPatternList, matches, pattern, findMatch … |  |
| `engine/RSD.java` | 360 | measure, encrypt, nBlocks, nTrials, BLK, Grade, Result, app | 近零扩散（流密码/无置换/1 轮级） / 扩散不足（二阶确认，≈2 轮级——RK·KPA·字典有戏） / 部分泄漏（≈3 轮级，统计攻击可尝试） / 扩散充分（3 轮以上等效：含 8/14 轮真 AES，黑盒统计不可细分） |
| `engine/EntropyProbe.java` | 356 | SEGMENTS, SEG_SIZE, MIN_BYTES_FOR_CURVE, FLAT_STDEV, LEVEL_LOW, LEVEL_HIGH, STRUCTURED_STDEV, TREND_MARGIN, DIRECTION_CHANGES_SAW, DIRECTION_CHANGES_MULTI, OPAQUE_NORM, COMPRESSED_REPETITION, UNAVAILABLE, getUNAVAILABLE … | 样本不足，未计算熵曲线 / 样本不足 / 整体低熵且平坦（明文、零填充或单一重复结构） / 整体高熵且平坦（加密数据或已压缩流的典型形态） |
| `engine/library/ProvenanceLibrary.java` | 355 | jpegGenerators, getJpegGenerators, aiMarkers, getAiMarkers, apkIndicators, getApkIndicators, compilerPackerTargets, getCompilerPackerTargets, deviceIdMaps, getDeviceIdMaps, zipPackers, getZipPackers, companies, getCompanies … | 产品线: / TC260:AIGC 的 ContentProducer / 文件名 / 像素层 |
| `MediaCaptureScreenKt$MediaCaptureScreen$startDownload$1.java` | 354 |  | 未知错误 |
| `engine/ContainerProbe.java` | 352 | MAX_CD_ENTRIES, ZIP_RULES, MIMETYPE_MAP, probeZip, head, tail, centralDir, isZip, firstLocalEntry, centralDirectoryNames, limit, localHeaderNames, u16, u32 … | Android 应用包（APK） / Java Web 应用归档（WAR） / Java 归档（JAR） / Word 启用宏文档 |
| `engine/library/AnalyzerLibrary.java` | 340 | dicts, getDicts, byAnalyzer, problems, getProblems, load, yamlText, source, byId, analyzerId, globalDicts, hitsFamily, dict, families … | : 缺 analyzer 字段，整本跳过 / 已存在（先出现的为准），整本跳过 / : 缺 gate 字段（按 L2 处理） / : 未知 gate 档「 |
| `engine/EncryptionBoundaryMapper.java` | 337 | LOW_NORM, HIGH_NORM, MIN_RUN, CROSS_VALIDATE_TOL, MIN_SEG_BYTES, UNAVAILABLE, getUNAVAILABLE, analyze, windows, stride, totalSize, highRuns, curve, buildVerdict … | 样本不足，未计算加密边界。 / 窗口样本过短，不足以做熵边界判定。 / 正逆向交叉验证通过 / 正逆向交叉验证未通过（边界模糊或多段结构） |
| `engine/library/SecurityAdviceLibrary.java` | 335 | value, alert, getAlert, nameAlert, getNameAlert, threats, getThreats, load, yamlText, threatById, size, Threat, AlertTemplate, NameAlert … |  |
| `MediaCaptureScreenKt$MediaCaptureScreen$4$1$1.java` | 325 |  | 未知错误 / 抓取中 / · 写入… |
| `engine/ContainerRisksAnalyzer.java` | 322 | getId, CD_SIG, CD_SIG_INT, MAX_ENTRIES, BOMB_RATIO, BOMB_ENTRY_RATIO, MANY_FILES, coveredIds, analyze, ctx, dict, zipSignals, head, entries … | 越界条目 / 个，例如「 / 」（共解析 / 条） |
| `engine/library/ForensicRangesLibrary.java` | 319 | entries, groupOrder, cache, load, yamlText, parseSpec, spec, lookup, orderOf, groupOf, gid, groupIds, groupSummary, dangerRank … | 极高 / 中-高 / 低-中 / %s %04X-%04X 与 %s %04X-%04X 重叠 |
| `engine/agst/AgstAnalyzer.java` | 307 | MIN_BYTES, MAX_BYTES, MIN_ENTROPY, MIN_FAMILY_JACCARD, shouldRun, run, context, uri, store, withStream, block, withDualChannel, base, familyHits … | 未知 |
| `engine/AiDetector.java` | 303 | SCAN_LIMIT, badSignatures, getBadSignatures, detect, head, fileName, markers, companies, detectMediaKind, buf, hasJpegSegment, data, marker, jsonValue … |  |
| `engine/library/KnowledgeLibrary.java` | 301 | byExt, byMagicKey, templates, magicEntries, value, size, getSize, load, yamlText, kind, template, name, match, ext … |  |
| `engine/library/FormatsLibrary.java` | 289 | byOffset, byFirstByte, byExt, byId, byKey, noSignature, value, noSignatureCount, getNoSignatureCount, formatCount, getFormatCount, magicCount, getMagicCount, load … |  |
| `engine/agst/AgstResult.java` | 273 | mode, blockSize, totalBlocks, tailRemainder, uniqueBlocks, repetitionRatio, topRepeatCount, peakLag, peakStrength, periodBlocks, aliasHint, blocks, summary, windowPeakBytes … |  |
| `engine/ContainerCategory.java` | 261 | rules, detect, header, detectEntry, describeIsoBmff, indexOfAscii, data, prefixMatch, offset, prefix, Hit, Rule, app | ZIP 容器 / ZIP 容器（空） / ZIP 容器（跨卷） / PNG 图像 |
| `engine/ByteView.java` | 244 | data, baseOffset, getData, getBaseOffset, size, getSize, fileOffset, has, len, u16le, u16be, u32le, u32be, i32le … |  |
| `engine/MagicAnnotator.java` | 222 | KNOWN, annotate, sigs, judge, judgePlaintext, toAscii, layoutSummary, lines, Line, app | ZIP 本地文件头（归档容器） / ZIP 中央目录结束记录 / ZIP 分卷标记 / Windows 可执行文件（MZ / PE） |
| `engine/agst/FingerprintDatabase.java` | 221 | context, onCreate, onUpgrade, oldVersion, newVersion, fileCount, upsert, fileName, size, fingerprints, candidatesFor, query, namesFor, ids … |  |
| `engine/agst/XorDiffResult.java` | 213 | keyLen, profileMean, adjacentMean, singleByte, multiByte, structural, boneColumns, profile, signature, summary, adjacentProbeMean, diffMap, diffMapControl, getKeyLen … |  |
| `engine/AnalyzerDispatcher.java` | 205 | registry, dupRegistry, register, analyzer, registeredIds, duplicateRegistrations, resolveFamilies, ctx, gateOpen, gate, level, dispatch, lib, failed … |  |
| `MainActivityKt$ForensicTerminalScreen$enterItem$3.java` | 204 |  |  |
| `engine/TailAnomalyProbe.java` | 185 | PHP_TAGS, LEVELDB_MAGIC, LEVELDB_FOOTER, TAIL_WINDOW, probe, head, tail, phar, fileSize, threshold, headIsPhp, headClaimsFormat, findPhpTag, startsWith … | 尾部 / 字节 / 清单校验通过 / 清单未通过校验 |
| `engine/agst/FamilyIndex.java` | 176 | inverted, names, fpSets, fileCount, getFileCount, add, fileId, fileName, fingerprints, jaccard, similarTo, query, topN, minJaccard … | 未知 |
| `MainActivityKt$ForensicTerminalScreen$4$1$2$54$1$1.java` | 174 |  | > 文件读取失败 |
| `MainActivityKt$ForensicTerminalScreen$doExport$1$hint$1.java` | 158 |  | > 报告已签名导出： / > 已导出脱敏分享版： / > 已导出完整明文档： / > 剪贴板中无有效密钥（需 64 位十六进制），导出已取消 |
| `engine/library/CryptoHintsLibrary.java` | 142 | value, entropyParams, getEntropyParams, containerRules, getContainerRules, toolAdvice, getToolAdvice, load, yamlText, triggerHigh, triggerLow, ruleById, ruleByContainer, container … |  |
| `MainActivityKt$ForensicTerminalScreen$decryptTkrx$1.java` | 141 |  | > 剪贴板中无有效密钥（需 64 位十六进制） / > 解密失败：密钥错误或密文已被篡改（GCM 认证未通过） / 证据链校验 ✓（报告未被篡改） / ⚠ 证据链校验失败：报告已被篡改 |
| `engine/PharProbe.java` | 138 | MARKER, MAX_FILES, probe, head, curveBytes, scan, data, build, where, isSpace, leU32, Result, app | 头部 / 字节 / 全文均匀采样（偏移不对应原文件） |
| `MainActivityKt$ForensicTerminalScreen$4$1$2$53$1$1.java` | 137 |  | > 报告读取成功（证据链校验 ✓ 未被篡改） / > ⚠ 报告已被篡改（TAIL-HASH 不匹配），以下正文仅供参考 / > 报告读取成功（未发现 TAIL-HASH） / > 报告中未找到可读正文 |
| `NavItem.java` | 128 | route, label, icon, getRoute, getLabel, getIcon, Home, Python, Forensic, Media, Quiz, Companion, app | 桌面 / 序列法医 / 媒体捕获 / 逆向题库 |
| `MainActivityKt$ForensicTerminalScreen$1$1$result$1.java` | 126 | step, total, name |  |
| `ComposableSingletons$MainActivityKt.java` | 121 |  | Python 练习器 / 逆向题库 |
| `engine/library/KnowledgeEntry.java` | 115 | name, exts, type, specificity, magic, sourceFormat, detail, batch, kind, extsNote, getId, getName, getExts, getType … |  |
| `MainActivityKt$ForensicTerminalScreen$enterItem$1.java` | 110 |  |  |
| `engine/library/ConclusionLibrary.java` | 110 | value, undetermined, getUndetermined, insufficient, getInsufficient, load, yamlText, size, Undetermined, Insufficient, app |  |
| `MediaCaptureScreenKt$MediaCaptureScreen$flyOnce$1.java` | 105 |  |  |
| `MainActivityKt$ForensicTerminalScreen$2$1.java` | 100 |  |  |
| `MainActivityKt$ForensicTerminalScreen$enterItem$2.java` | 100 |  | > 文件读取失败 |
| `MainActivityKt$TerminalSpinner$1$1.java` | 95 |  |  |
| `MainActivityKt$ForensicTerminalScreen$decryptTkrx$1$result$1.java` | 94 |  |  |
| `MainActivityKt$ForensicTerminalScreen$doExport$1.java` | 89 |  |  |
| `engine/AnalyzerContext.java` | 86 | head, tail, centralDir, size, fileName, ext, level, containerCategory, entryCategory, topType, getHead, getTail, getCentralDir, getSize … |  |
| `engine/EvidenceBlock.java` | 85 | analyzerId, signalId, title, risk, scope, where, finding, offset, note, source, getAnalyzerId, getSignalId, getTitle, getRisk … |  |
| `MainActivityKt$ForensicTerminalScreen$refreshList$1.java` | 84 |  |  |
| `MainActivityKt$ForensicTerminalScreen$4$1$2$53$1$1$bytes$1.java` | 83 |  |  |
| `MainActivityKt$ForensicTerminalScreen$enterItem$2$r$1.java` | 80 |  |  |
| `engine/DispatchResult.java` | 80 | blocks, ran, gatedOut, unimplemented, uncovered, families, getBlocks, getRan, getGatedOut, getUnimplemented, getUncovered, getFamilies, risky, getRisky … |  |
| `MainActivityKt$ForensicTerminalScreen$3$1.java` | 77 |  |  |
| `MainActivityKt$ForensicTerminalScreen$treeLauncher$1$1$1.java` | 77 |  |  |
| `DeclareSection.java` | 76 | title, body, getTitle, getBody, component1, component2, copy, equals, other, hashCode, toString, app |  |
| `MainActivityKt$ForensicTerminalScreen$1$1.java` | 76 |  |  |
| `MainActivityKt$ForensicTerminalScreen$4$1$2$54$1$1$sample$1.java` | 63 |  |  |
| `MediaCaptureScreenKt$MediaCaptureScreen$6$1.java` | 61 |  |  |
| `MainActivityKt$ForensicTerminalScreen$enterItem$3$sample$1.java` | 60 |  |  |
| `engine/agst/FamilyHit.java` | 60 | fileId, fileName, jaccard, sharedFps, totalFps, getFileId, getFileName, getJaccard, getSharedFps, getTotalFps, band, getBand, app | 同源/同批次 / 同家族 / 弱关联 |
| `MainActivityKt$ForensicTerminalScreen$enterItem$3$visible$1.java` | 58 |  |  |
| `engine/agst/AgstScale.java` | 58 | blockSize, totalBlocks, uniqueBlocks, repetitionRatio, topRepeatCount, peakLag, peakStrength, getBlockSize, getTotalBlocks, getUniqueBlocks, getRepetitionRatio, getTopRepeatCount, getPeakLag, getPeakStrength … |  |
| `MainActivityKt$ForensicTerminalScreen$enterItem$3$result$1.java` | 52 |  |  |
| `MainActivityKt$ForensicTerminalScreen$4$1$2$54$1$1$result$1.java` | 49 |  |  |
| `engine/agst/BlockStat.java` | 42 | index, fingerprint, count, label, getIndex, getFingerprint, getCount, getLabel, app |  |
| `engine/library/KnowledgeHit.java` | 38 | entry, viaExt, viaMagic, getEntry, getViaExt, getViaMagic, app |  |
| `MediaCaptureScreenKt$MediaCaptureScreen$resolveWithFallback$1.java` | 36 |  |  |
| `MainActivity.java` | 26 | onCreate, savedInstanceState, app |  |
| `engine/agst/ChunkLabel.java` | 24 | HEADER, PERIODIC, DATA, PADDING, app |  |
| `engine/agst/ModeGuess.java` | 23 | BLOCK_ALIGNED, STREAM_LIKE, UNKNOWN, app |  |
| `engine/Analyzer.java` | 19 | getId, analyze, ctx, dict, coveredIds, app |  |
| `BuildConfig.java` | 12 |  |  |

## 详细：逐个文件

### `engine/TextForensics.java`  (3662 行, 197.4 KB)

- 函数：VOWELS、EN_FREQ、BAD_BIGRAMS、GOOD_BIGRAMS、HEAD_TOP、TAIL_TOP、DELIMITERS、SHORT_TEXT_LEN、MIN_CAESAR_CORR、SHORT_MIN_WORD_SCORE、COMMON_WORDS、CODE_WORDS、analyze、text、lib、cipherCapabilityNote、detectSignals、decrypted、matchSignal、norm、normDec、riskRank、findPlainFragments、isPlausibleEnglishWord、detectResidual、dec、detectCharset、isValidUtf8、cont、hasUtf16Pattern、blockStats、detectLanguage、blocks、blockPct、name、detectConfusables、latinInTokenAt、idx、detectMixedScript、isConfusableBlockLetter、confusableBlockName、asciiPct、suspectedHomoglyphNote、mixed、MIN_FOREIGN_RATIO、VIGENERE_MIN_LETTERS、CIPHER_SAMPLE_LIMIT、MIN_CIPHER_LETTERS、detectMojibake、detectEncodings、tryDecodeBytes、COMMON_HANZI、COMMON_WORDS_CN、SECONDARY_HANZI、HACKER_JARGON、MEME_WHITELIST、fragmentMixCheck、xorDecrypt、bytes、key、utf8StructOk、utf8CjkScore、keySortKey、colCandidates、col、top、colCandidatesEnglish、lag3Autocorr、utf8MixedScore、containsAnyOf、words、kind、API_MARKERS、toPrintable、detectXorShape、looksLikeStructuredData、xorScore、toHexStr、KPA_TLD、URL_PATH_CHARS、getURL_PATH_CHARS、URL_PATH_CHARS$delegate、IOC_WORDS、anchorShape、prefix、anchorOk、httpRequestOk、httpRequestShapeOk、configAnchorOk、urlOkAt、urlStructOk、hasStructuralUrl、peStructOk、zipStructOk、iocScore、classifyXor、englishTextOk、configLikeOk、usableKey、isCodeToken、detectXor、xorReadabilityScore、featureScore、rkLagCorrelation、classifyPlaintext、base64Decodeable、detectHashes、detectProtocols、detectMisc、detectCiphers、caesarCrack、letters、short、wordEvidence、commonWordScore、caesarShift、shift、atbash、freqCorr、indexOfCoincidence、chineseReadability、readabilityScore、probeDelimiter、boundaryDensity、fmt1、fmt2、fmt3、fmtPct、Hit、CipherKind、CipherHit、ConfusableHit、BlockStat、ReadabilityVerdict、ReadabilityResult、KbHit、PlainFragment、SignalHit、Result、FragmentMixLevel、FragmentMixResult、XorKind、XorShape、XorTuning、XorOut、XorCand、app
- 中文：你好；世界；我们；你们；他们；我的

### `MainActivityKt.java`  (2233 行, 138.0 KB)

- 函数：AppRoot、HomeScreen、onUnlock、TerminalSpinner、text、color、monoFont、fontSize、toTerminalColor、ForensicTerminalScreen、tkrxUnlocked、writeExport、ctx、name、data、TerminalButton、modifier、enabled、isActive、onClick、PlaceholderScreen、PreviewMainScreen、app、backStackEntry、tapCount、idx、libStatus、libSummary、libStep、libStepTotal、libLoadingName、menuState、ivMode、ivFileA、currentUri、dirStack、entries、selectedIndex、page、totalEntries、pathText、analyzingStep、reportLines、reportMeta、reportVisible、reportTyping、reportMode、lastResult、reportEpoch、instantReport、reportList、exportHint、befUri、befName、exportFrom、viewingReportId、tkrxUri、tkrxName、visibleCharCount
- 中文：TKRX 加密导出已解锁：密钥将在导出时随机生成并复制到剪贴板，请妥善保存；输出中...；正在加载特征库...；初始化；正在加载特征库[；正在加载下一个[

### `engine/VisibleWatermarkDetector.java`  (2094 行, 88.4 KB)

- 函数：WORK_W、WIN_W、WIN_H、SCALES、COARSE_STEP、FINE_RADIUS、ENGINES、thresholdFor、templateCount、looksLikeImage、head、templateCache、loadTemplate、context、path、detect、uri、decodeWindow、bestMatch、gray、tpl、imageW、winPixelW、winX、winY、scaleTemplate、frac、ncc、img、step、xLo、xHi、yLo、yHi、Engine、Match、Result、Gray、Scaled、app
- 中文：豆包AI生成；即梦AI

### `MediaCaptureEngine.java`  (1833 行, 99.4 KB)

- 函数：resolve、shareLink、detectPlatform、link、TIMEOUT、fetchHtml、desktop、UA_DESKTOP、openConnection、url、detectCharset、contentType、isPrivateHost、parseDouyin、html、findDouyinImages、raw、isDouyinImageUrl、parseKuaishou、parseBilibili、parseXigua、parseTwitter、parseTwitterApiBody、body、parseGeneric、platform、findVideoUrlInJson、findPlayAddrInJson、unescapeJson、findOgVideo、findOgImages、makeVideo、title、referer、makeImage、index、sanitize、name、download、context、media、treeUri、onProgress、downloadToTree、streamDownload、out、mimeFor、splitLinks、normalizeTitle、extractDouyinId、awemeIdOf、aweme、parseDouyinApiBody、targetId、preferImages、pickBestVideoUrl、video、deepArray、root、key、depth、deepObject、isVideoUrl、Platform、ResolvedMedia、JobLimits、ResolveException、DownloadResult、app
- 中文：抖音；快手；B站；微博；小红书；西瓜视频

### `MediaCaptureScreenKt.java`  (1707 行, 122.1 KB)

- 函数：MediaCaptureScreen、declareSections、DeclareDialog、onCancel、onConfirm、onOpenSection、DeclareSectionDialog、key、onBack、greetingText、MediaPreviewDialog、medias、onDismiss、onSave、onClear、diag、app、clicks、isPro、linkInput、dialogVisible、toastVisible、toastDetail、toastCount、toastPath、declareVisible、subKey、agreed、working、workText、errorVisible、errorText、webView、webDialogVisible、saveTreeUri、lastSavedUri、previewList、previewVisible、toastOffset、toastAlpha
- 中文：无法打开文件，请到所选文件夹中查看。；ByteForensic 诊断；⚠ 警告；媒体捕获Pro？；▎这是什么；「媒体捕获 Pro」是严格关闭的隐藏功能，用于安卓本地网络的抓包安全自查。它的主要用途并非嗅探下载，而是在您怀疑数据正在丢失时进行定点监控。

### `engine/ReportPackager.java`  (1669 行, 92.7 KB)

- 函数：MAGIC、getMAGIC、CIPHER_MAGIC、getCIPHER_MAGIC、HEADER_PREFIX、TXT_HEADER_PREFIX、TXT_BODY_SEP、TAIL_TAG、pack、reportText、analysisJson、sampleSha256、chainTime、generatorVersion、tBirth、reportLines、buildAnalysisJson、sha256Hex、data、verify、bytes、indexOfBytes、hay、needle、from、isBefReport、head、isFakeShell、hasMagic、HEAD_TAG8、headerOffset、kindOf、packText、sanitizeText、sanitize、text、maskHash、GCM_NONCE_LEN、GCM_TAG_LEN、encryptContainer、tkrBytes、key、decryptContainer、tkrxBytes、isBefCipher、Packed、VerifyResult、TkrGhost、app
- 中文：[路径已隐藏]；AES-256 需要 32 字节密钥（当前；.tkrx 容器不完整（；字节）

### `engine/ReportFormatter.java`  (1476 行, 86.5 KB)

- 函数：BRIEF_EVIDENCE、CURVE_COLS、format、mode、renderBoundaryMap、out、brief、renderBefIntegrity、broken、renderAgst、renderXorDiff、fmt2、hexToBytes、hex、renderXorHeatmap、cipherHex、plainHex、INTENSITY_RAMP、intensityLevel、count、agstMap、layoutSegments、maxSegs、pct、pickCryptoHeadline、formatCrypto、renderTextAnalysisBlocks、structureWord、stdev、fmt3、fmtPct、confLabel、renderSignalTpl、tpl、sig、riskLabel、renderByteLayout、sigs、sourceFormat、renderTailAnomaly、reg、renderAnalyzerBlocks、renderFilenameAlert、fill、vars、emitProse、label、prose、style、safetyLabel、humanizeEvidence、raw、formatSize、size、Style、Mode、Line、CryptoHeadline、app
- 中文：正逆向交叉验证通过；交叉验证未通过；▸ 加密边界: 偏移；进入高熵区（；▸ 加密边界:；整份文件疑似全量加密/压缩

### `engine/ForensicEngine.java`  (1275 行, 93.6 KB)

- 函数：analyze、sample、visible、looksLikeDescription、name、looksLikePlaceholder、looksLikePlaceholder$app、visibleEvidence、pseudoFormat、ent、tier、verifyStructure、format、confidenceCeiling、score、candidates、sampleSize、softmax、scores、interpretationBand、uniformFillValue、data、printableAsciiRatio、emptyResult、reason、hexHead、preferHit、startsWith、sig、startsWithAscii、offset、findBytes、findAscii、Level、AnalysisResult、Companion、app
- 中文：未知格式；%.2f，阈值 %.2f）；画面右下角匹配到「；」可见水印（模板匹配相关度；右下角同一区域对「；」模板的相关度只有 %.2f，不足阈值

### `engine/library/TextCryptoLibrary.java`  (1257 行, 72.9 KB)

- 函数：encodings、getEncodings、ciphers、getCiphers、hashes、getHashes、charsets、getCharsets、unicodeBlocks、getUnicodeBlocks、confusables、getConfusables、mojibakePatterns、getMojibakePatterns、languages、getLanguages、protocols、getProtocols、miscMarkers、getMiscMarkers、knowledgeBase、getKnowledgeBase、value、confusableWarning、getConfusableWarning、readabilitySpec、getReadabilitySpec、plainSignals、getPlainSignals、signalTemplate、getSignalTemplate、load、yamlText、loadSignals、kbFor、kbById、EncEntry、CipherEntry、HashEntry、CharsetEntry、BlockEntry、ConfusableMember、ConfusableGroup、MojibakePattern、LanguageEntry、ProtocolMarker、MiscMarker、KbEntry、PlainSignalEntry、SignalTemplateEntry、app

### `DouyinWebResolver.java`  (879 行, 70.4 KB)

- 函数：TIMEOUT_MS、SETTLE_MS、mainHandler、EXTRACT_JS、fetchApiJs、awemeId、HOOK_JS、ROUTER_JS、value、lastDiag、getLastDiag、MIN_VIDEO_AREA、resolve、context、shareLink、webView、callback、Callback、VideoCand、app
- 中文：正在嗅探分享页 · 定位作品…；抖音解析超时（30s），请检查网络后重试。；抖音视频；抖音视频.mp4；抖音作品；(内联

### `ComposableSingletons$MediaCaptureScreenKt.java`  (864 行, 58.4 KB)
- 中文：ByteForensic V2.1.0 · 媒体捕获 Pro V1.5.0；媒体捕获 V1.5.0；监测模块已加载 · 白名单已配备 · 待用户权限授予；是否确定启用媒体捕获Pro；请输入分享链接，最多五条，逗号分隔；复制诊断

### `engine/PinyinVigenere.java`  (823 行, 43.5 KB)

- 函数：SM_YP、ZERO_FINALS、Y_SPECIAL、W_SPECIAL、YU_SPECIAL、EMPTY_I、syllables、getSyllables、syllables$delegate、PINYIN_FREQ、PINYIN_WORDS、column、cipher、caesarDec、shift、vigenereDecrypt、key、syllableSegment、text、longestLegalRatio、longestLegalSegment、detectPhaseSegments、globalKey、globalLongest、collectLegalSegments、out、rotateKey、pinyinColScore、seq、pinyinScoreV2、longestRatio、pinyinMainLayer、pinyinHillClimb、solve、PINYIN_MIN_LETTERS、CrackResult、PhaseSegment、app
- 中文：置信度不足；完全命中；部分命中

### `engine/CryptoAnalyzer.java`  (758 行, 38.5 KB)

- 函数：analyze、head、entropyBytes、hints、analyzeZip、analyzePdf、analyzeRar5、analyzeRar4、analyzeLuks、analyzeLuks2、rule、jsonString、json、key、jsonNumber、jsonNumberFrom、from、jsonStringAfter、anchor、jsonNumberAfter、jsonStringFrom、analyzeSqlite、KNOWN_SIGNATURES、detectPgp、startsWith、data、offset、sig、startsWithAscii、le16、off、be16、ascii、len、vintLen、readVint、shannonEntropy、CryptoResult、app
- 中文：OpenPGP 容器（对称加密包解析属后续版本）；7z 容器（头部加密检测需解析 StartHeader，后续版本）；压缩方法 99 + extra field 0x9901 强度字节=；压缩方法 99（WinZip AES），extra 未完整解析；PKWARE 强加密（读 extra 0x0017 定算法）；general purpose bit 6 置位

### `engine/agst/AgstCore.java`  (631 行, 30.3 KB)

- 函数：AES_BLOCK、DEFAULT_MAX_K、DEFAULT_MAX_BLOCKS、PERIODIC_THRESHOLD、HEADER_CAP、probeMode、size、fingerprint、block、scanBlocks、input、blockSize、maxBlocks、lagAutocorr、fps、kMax、detectPeak、aliasHint、peakLag、DUAL_CHANNEL_MAX_BYTES、WINDOW_DATA_LIMIT、windowAutocorr、data、wsize、kMaxBytes、windowPeak、dualChannel、blockPeakLag、winAc、labelChunks、counts、summarize、blocks、DIFF_STRUCTURAL_THRESHOLD、DIFF_BONE_THRESHOLD、XOR_SAMPLE_BLOCKS、DIFF_COPRIME_STRIDE、ALIAS_MARGIN、diffProfile、kLen、stride、diffMap、rows、shannonOf、freq、total、profileSignature、profile、xorDiffAnalysis、transcribe、ScanData、app
- 中文：观测周期；块）。按混叠定律 lcm(P,16)=；，真实周期 P 是；的因子；；P 非 16 倍数，需滑动窗口反解；滑窗滞后超限

### `engine/ZipRecovery.java`  (630 行, 36.3 KB)

- 函数：CRC_TABLE、crcUpdate、crc、detectPseudo、localFlag、centralFlag、method、csize、usize、encryptedData、tryInflate、data、repairPseudo、original、localHeaderOffset、centralDirOffsets、crackZipCrypto、crc32、words、maxAttempts、crackAesZip、payload、strength、COMMON_WORDS、weakPasswords、quickProbe、Keys、Pseudo、CrackResult、app
- 中文：未声称加密；local 标志位 bit0=1（声称加密）；，但中央目录标志位 bit0=；（不一致）；；数据无需密钥即可解开 → 伪加密；；数据无法直接解开 → 真加密

### `engine/library/SyntaxLibrary.java`  (616 行, 35.0 KB)

- 函数：sigs、getSigs、families、getFamilies、lexicon、getLexicon、sigById、familyById、lexiconById、loadSigs、yamlText、loadFamilies、loadLexicon、byId、family、entry、familyLabel、detectOrder、familyId、duplicates、getDuplicates、danglingFamilies、size、num、def、strList、featureList、defaultWeight、feature、badFeatures、getBadFeatures、Feature、Density、Sig、Family、Lexicon、Companion、app
- 中文：权重；需共现；条；有排除；行密度 ≥

### `engine/Sampler.java`  (588 行, 30.5 KB)

- 函数：HEAD_SIZE、TAIL_SIZE、BLOCK_SIZE、BLOCK_COUNT、CURVE_SEGMENTS、CURVE_SEG_SIZE、HASH_FULL_MAX、MAX_CENTRAL_DIR、sample、context、uri、displayName、readCentralDir、size、tail、leU32、readCurveWindows、sliceWindows、input、head、tailBuf、sliceWindows$app、readFully、buf、max、offset、skipExactly、Sample、app

### `engine/yaml/MiniYaml.java`  (583 行, 26.8 KB)

- 函数：parse、text、countIndent、buildNode、lines、index、parentIndent、buildSequence、isMappingLine、buildMapping、isSequenceItem、findKeyEnd、stripComment、unescapeDouble、readMultilineQuoted、rest、closingIndex、unquote、parseScalar、raw、parseInlineList、parseInlineMap、splitInline、asMap、node、asList、asString、Line、app

### `engine/ArchiveTriage.java`  (568 行, 34.0 KB)

- 函数：ZIP_LOCAL_SIG、ZIP_CENTRAL_SIG、AES_EXTRA_ID、triageZip、head、centralDir、fileName、u16、off、u32、parseZipLocalHeader、parseZipCentralFirst、scanAesExtra、start、len、parseCentralNames、triagePdf、tail、triage、Kind、Breakability、Result、ZipEntry、app
- 中文：无加密；可直接打开（不设防）；算法可攻（需专用工具）；依赖口令强度（字典/掩码）；当前无实用攻击；未发现 /Encrypt 引用（trailer 明文可见）

### `engine/ForensicTextProbe.java`  (527 行, 28.6 KB)

- 函数：MAX_SCAN、ZALGO_RUN、MAX_SAMPLE、CONTEXT_PAD、RTL_MAIN_PERCENT、NORMAL_IN_TEXT、probe、text、lib、probeName、name、nameAlertVars、occ、fileName、count、unicodeName、KEEP_UPPER、titleWord、scriptLabel、contextAround、start、end、appendVisible、from、Occ、GroupHit、Result、NameOcc、app
- 中文：极高；（该码点未被 Unicode 分配）；阿拉伯语系；希伯来语系；叙利亚语系；西里尔语系

### `engine/IvReuseDetector.java`  (470 行, 25.2 KB)

- 函数：RANDOM_IC、REUSE_IC_THRESHOLD、SEGMENT_SIZE、MAP_BLOCKS、compare、aSize、bSize、analyze、xor、headA、headB、indexOfCoincidence、data、from、shannonEntropy、formatRange、readFully、input、buf、len、Result、app
- 中文：样本过短（；B），不足以做统计判定。；明文相同；段（；，XOR 全零）；明文差泄漏

### `engine/library/LibraryLoader.java`  (468 行, 28.0 KB)

- 函数：value、formats、getFormats、provenance、getProvenance、cryptoHints、getCryptoHints、registry、getRegistry、aiProvenance、getAiProvenance、textCrypto、getTextCrypto、knowledge、getKnowledge、securityAdvice、getSecurityAdvice、syntax、getSyntax、forensicRanges、getForensicRanges、conclusions、getConclusions、analyzers、getAnalyzers、loaded、getLoaded、load、context、onStep、name、step、total、readAsset、LoadResult、app

### `engine/MaldocAnalyzer.java`  (440 行, 24.7 KB)

- 函数：getId、PDF_MAGIC、OLE_MAGIC、PDF_TOKEN_SIGNAL、JS_TOKEN、DOC_EXTS、coveredIds、analyze、ctx、dict、pdfSignals、head、tail、out、offsetOf、oleSignals、oleStreamNames、readOleName、off、byteLen、oleStreamOffset、ooxmlSignals、centralDir、zipEntryNames、genericSignals、emit、signalId、finding、offset、app
- 中文：OLE 目录含 VBA 工程流（；）——文档带宏；VBA 工程模块名含执行/下载/注入类关键词：；OLE 目录含嵌入对象流（Ole10Native）——内嵌第二阶段载荷载体；OLE 目录含公式编辑器对象流（；）——CVE-2017-11882 遗产攻击面

### `engine/library/AiProvenanceLibrary.java`  (429 行, 22.5 KB)

- 函数：methods、getMethods、limits、getLimits、generators、getGenerators、removals、getRemovals、hitWording、getHitWording、setHitWording、missWording、getMissWording、setMissWording、missDetail、getMissDetail、setMissDetail、load、yamlText、methodById、limitById、generatorOf、vendor、metadataRemovals、pixelRemoval、visibleRemoval、size、Method、Limit、Generator、Removal、app

### `engine/library/RegistryLibrary.java`  (405 行, 20.6 KB)

- 函数：byKey、byNameNorm、byExt、value、size、getSize、load、yamlText、lookup、key、name、lookupByExt、ext、contentVerified、entry、head、magicAnyMatch、specs、lookupBestByExt、extIndexSize、putKey、rankOf、Companion、app

### `engine/TextProbe.java`  (385 行, 16.6 KB)

- 函数：PRINTABLE_MIN、ENTROPY_MAX、PROBE_BYTES、probe、data、entropy、classify、text、looksLikeDelimited、lines、printableRatio、fmt2、pct、Verdict、app
- 中文：空样本；样本含；个 NUL 字节，是二进制数据；可打印字节占比；，低于文本下限；香农熵

### `engine/SyntaxScorer.java`  (374 行, 20.8 KB)

- 函数：MARGIN、MIN_SCORE、TEXT_WINDOW、MAX_EVIDENCE、regexCache、badPatterns、score、text、lib、badPatternCount、badPatternList、matches、pattern、findMatch、compile、evalFeature、lineAt、normalize、fmt、normalizedPatterns、Hit、Result、app

### `engine/RSD.java`  (360 行, 19.0 KB)

- 函数：measure、encrypt、nBlocks、nTrials、BLK、Grade、Result、app
- 中文：近零扩散（流密码/无置换/1 轮级）；扩散不足（二阶确认，≈2 轮级——RK·KPA·字典有戏）；部分泄漏（≈3 轮级，统计攻击可尝试）；扩散充分（3 轮以上等效：含 8/14 轮真 AES，黑盒统计不可细分）；样本不足，无法判定；无有效差分样本

### `engine/EntropyProbe.java`  (356 行, 20.6 KB)

- 函数：SEGMENTS、SEG_SIZE、MIN_BYTES_FOR_CURVE、FLAT_STDEV、LEVEL_LOW、LEVEL_HIGH、STRUCTURED_STDEV、TREND_MARGIN、DIRECTION_CHANGES_SAW、DIRECTION_CHANGES_MULTI、OPAQUE_NORM、COMPRESSED_REPETITION、UNAVAILABLE、getUNAVAILABLE、analyze、windows、stride、entropyBytes、stdevOf、curve、mean、repetitionRate、data、topBlocks、take、classify、directionChanges、renderCurve、cols、envelope、glyph、Block、Result、app
- 中文：样本不足，未计算熵曲线；样本不足；整体低熵且平坦（明文、零填充或单一重复结构）；整体高熵且平坦（加密数据或已压缩流的典型形态）；整体中等熵且平坦（结构化二进制或游程段）；头低尾高（开头是明文或头部结构，主体是压缩/加密数据）

### `engine/library/ProvenanceLibrary.java`  (355 行, 22.6 KB)

- 函数：jpegGenerators、getJpegGenerators、aiMarkers、getAiMarkers、apkIndicators、getApkIndicators、compilerPackerTargets、getCompilerPackerTargets、deviceIdMaps、getDeviceIdMaps、zipPackers、getZipPackers、companies、getCompanies、tc260Producers、getTc260Producers、dqtIndex、load、yamlText、lookupDqt、dqtHex、jpegCount、aiMarkerCount、Company、app
- 中文：产品线:；TC260:AIGC 的 ContentProducer；文件名；像素层；缺少相机参数

### `MediaCaptureScreenKt$MediaCaptureScreen$startDownload$1.java`  (354 行, 12.9 KB)
- 中文：未知错误

### `engine/ContainerProbe.java`  (352 行, 19.8 KB)

- 函数：MAX_CD_ENTRIES、ZIP_RULES、MIMETYPE_MAP、probeZip、head、tail、centralDir、isZip、firstLocalEntry、centralDirectoryNames、limit、localHeaderNames、u16、u32、indexOf、hay、needle、from、Match、ZipRule、LocalEntry、app
- 中文：Android 应用包（APK）；Java Web 应用归档（WAR）；Java 归档（JAR）；Word 启用宏文档；Excel 启用宏工作簿；PowerPoint 启用宏演示文稿

### `engine/library/AnalyzerLibrary.java`  (340 行, 18.9 KB)

- 函数：dicts、getDicts、byAnalyzer、problems、getProblems、load、yamlText、source、byId、analyzerId、globalDicts、hitsFamily、dict、families、signalCount、size、Signal、Dict、Companion、app
- 中文：: 缺 analyzer 字段，整本跳过；已存在（先出现的为准），整本跳过；: 缺 gate 字段（按 L2 处理）；: 未知 gate 档「；」（按 L2 处理）；: 未知族键「

### `engine/EncryptionBoundaryMapper.java`  (337 行, 21.0 KB)

- 函数：LOW_NORM、HIGH_NORM、MIN_RUN、CROSS_VALIDATE_TOL、MIN_SEG_BYTES、UNAVAILABLE、getUNAVAILABLE、analyze、windows、stride、totalSize、highRuns、curve、buildVerdict、hasBoundary、runs、boundarySeg、crossValidated、plainRatio、cryptoRatio、multiSegment、formatSize、off、Result、app
- 中文：样本不足，未计算加密边界。；窗口样本过短，不足以做熵边界判定。；正逆向交叉验证通过；正逆向交叉验证未通过（边界模糊或多段结构）；检出；个高熵区段，疑似分段封装（明文/加密交替）。

### `engine/library/SecurityAdviceLibrary.java`  (335 行, 20.2 KB)

- 函数：value、alert、getAlert、nameAlert、getNameAlert、threats、getThreats、load、yamlText、threatById、size、Threat、AlertTemplate、NameAlert、Companion、app

### `MediaCaptureScreenKt$MediaCaptureScreen$4$1$1.java`  (325 行, 11.5 KB)
- 中文：未知错误；抓取中；· 写入…

### `engine/ContainerRisksAnalyzer.java`  (322 行, 18.0 KB)

- 函数：getId、CD_SIG、CD_SIG_INT、MAX_ENTRIES、BOMB_RATIO、BOMB_ENTRY_RATIO、MANY_FILES、coveredIds、analyze、ctx、dict、zipSignals、head、entries、out、tarSignals、looksLikeTar、parseCentralDirectory、emit、signalId、finding、offset、fmt、CdEntry、app
- 中文：越界条目；个，例如「；」（共解析；条）；类型字段异常；条，例如「

### `engine/library/ForensicRangesLibrary.java`  (319 行, 17.7 KB)

- 函数：entries、groupOrder、cache、load、yamlText、parseSpec、spec、lookup、orderOf、groupOf、gid、groupIds、groupSummary、dangerRank、danger、isEmpty、size、badSpecs、getBadSpecs、overlaps、RangeEntry、app
- 中文：极高；中-高；低-中；%s %04X-%04X 与 %s %04X-%04X 重叠

### `engine/agst/AgstAnalyzer.java`  (307 行, 16.8 KB)

- 函数：MIN_BYTES、MAX_BYTES、MIN_ENTROPY、MIN_FAMILY_JACCARD、shouldRun、run、context、uri、store、withStream、block、withDualChannel、base、familyHits、queryFps、excludeFileId、readPrefix、limit、app
- 中文：未知

### `engine/AiDetector.java`  (303 行, 15.1 KB)

- 函数：SCAN_LIMIT、badSignatures、getBadSignatures、detect、head、fileName、markers、companies、detectMediaKind、buf、hasJpegSegment、data、marker、jsonValue、key、hasPngChunkType、type、indexOfAscii、better、cur、next、short、Verdict、app

### `engine/library/KnowledgeLibrary.java`  (301 行, 16.0 KB)

- 函数：byExt、byMagicKey、templates、magicEntries、value、size、getSize、load、yamlText、kind、template、name、match、ext、header、matchExt、matchMagicOnly、excludeExt、matches、sig、app

### `engine/library/FormatsLibrary.java`  (289 行, 15.5 KB)

- 函数：byOffset、byFirstByte、byExt、byId、byKey、noSignature、value、noSignatureCount、getNoSignatureCount、formatCount、getFormatCount、magicCount、getMagicCount、load、yamlText、matchMagic、header、maxOffset、key、qualityOf、sig、matches、offset、indexOf、haystack、needle、matchExt、ext、extIndexSize、Companion、app

### `engine/agst/AgstResult.java`  (273 行, 18.3 KB)

- 函数：mode、blockSize、totalBlocks、tailRemainder、uniqueBlocks、repetitionRatio、topRepeatCount、peakLag、peakStrength、periodBlocks、aliasHint、blocks、summary、windowPeakBytes、dualChannel、scales、familyHits、xorDiff、getMode、getBlockSize、getTotalBlocks、getTailRemainder、getUniqueBlocks、getRepetitionRatio、getTopRepeatCount、getPeakLag、getPeakStrength、getPeriodBlocks、getAliasHint、getBlocks、getSummary、getWindowPeakBytes、getDualChannel、getScales、getFamilyHits、getXorDiff、hasStructure、getHasStructure、component1、component2、component3、component4、component5、component6、component7、component8、component9、component10、component11、component12、component13、component14、component15、component16、component17、component18、copy、equals、other、hashCode、toString、app

### `engine/ContainerCategory.java`  (261 行, 15.4 KB)

- 函数：rules、detect、header、detectEntry、describeIsoBmff、indexOfAscii、data、prefixMatch、offset、prefix、Hit、Rule、app
- 中文：ZIP 容器；ZIP 容器（空）；ZIP 容器（跨卷）；PNG 图像；JPEG 图像；GIF 图像

### `engine/ByteView.java`  (244 行, 10.5 KB)

- 函数：data、baseOffset、getData、getBaseOffset、size、getSize、fileOffset、has、len、u16le、u16be、u32le、u32be、i32le、u64le、bytes、ascii、asciiZ、maxLen、indexOf、needle、from、indexOfAscii、startsWith、prefix、startsWithAscii、findAllAscii、limit、slice、hex、app

### `engine/MagicAnnotator.java`  (222 行, 12.9 KB)

- 函数：KNOWN、annotate、sigs、judge、judgePlaintext、toAscii、layoutSummary、lines、Line、app
- 中文：ZIP 本地文件头（归档容器）；ZIP 中央目录结束记录；ZIP 分卷标记；Windows 可执行文件（MZ / PE）；ELF 可执行文件（Linux）；gzip 压缩流

### `engine/agst/FingerprintDatabase.java`  (221 行, 12.3 KB)

- 函数：context、onCreate、onUpgrade、oldVersion、newVersion、fileCount、upsert、fileName、size、fingerprints、candidatesFor、query、namesFor、ids、readFingerprints、fileId、trimToCapacity、Companion、app

### `engine/agst/XorDiffResult.java`  (213 行, 13.3 KB)

- 函数：keyLen、profileMean、adjacentMean、singleByte、multiByte、structural、boneColumns、profile、signature、summary、adjacentProbeMean、diffMap、diffMapControl、getKeyLen、getProfileMean、getAdjacentMean、getSingleByte、getMultiByte、getStructural、getBoneColumns、getProfile、getSignature、getSummary、getAdjacentProbeMean、getDiffMap、getDiffMapControl、component1、component2、component3、component4、component5、component6、component7、component8、component9、component10、component11、component12、component13、copy、equals、other、hashCode、toString、app

### `engine/AnalyzerDispatcher.java`  (205 行, 11.5 KB)

- 函数：registry、dupRegistry、register、analyzer、registeredIds、duplicateRegistrations、resolveFamilies、ctx、gateOpen、gate、level、dispatch、lib、failed、getFailed、clearFailures、app

### `MainActivityKt$ForensicTerminalScreen$enterItem$3.java`  (204 行, 13.7 KB)

### `engine/TailAnomalyProbe.java`  (185 行, 10.9 KB)

- 函数：PHP_TAGS、LEVELDB_MAGIC、LEVELDB_FOOTER、TAIL_WINDOW、probe、head、tail、phar、fileSize、threshold、headIsPhp、headClaimsFormat、findPhpTag、startsWith、data、matches、sig、tailWindow、Finding、Result、app
- 中文：尾部；字节；清单校验通过；清单未通过校验；文件末；字节（footer 共 48 字节）

### `engine/agst/FamilyIndex.java`  (176 行, 9.4 KB)

- 函数：inverted、names、fpSets、fileCount、getFileCount、add、fileId、fileName、fingerprints、jaccard、similarTo、query、topN、minJaccard、excludeFileId、app
- 中文：未知

### `MainActivityKt$ForensicTerminalScreen$4$1$2$54$1$1.java`  (174 行, 10.3 KB)
- 中文：> 文件读取失败

### `MainActivityKt$ForensicTerminalScreen$doExport$1$hint$1.java`  (158 行, 10.4 KB)
- 中文：> 报告已签名导出：；> 已导出脱敏分享版：；> 已导出完整明文档：；> 剪贴板中无有效密钥（需 64 位十六进制），导出已取消；> 已加密导出：；> 未知导出格式：

### `engine/library/CryptoHintsLibrary.java`  (142 行, 7.5 KB)

- 函数：value、entropyParams、getEntropyParams、containerRules、getContainerRules、toolAdvice、getToolAdvice、load、yamlText、triggerHigh、triggerLow、ruleById、ruleByContainer、container、app

### `MainActivityKt$ForensicTerminalScreen$decryptTkrx$1.java`  (141 行, 8.1 KB)
- 中文：> 剪贴板中无有效密钥（需 64 位十六进制）；> 解密失败：密钥错误或密文已被篡改（GCM 认证未通过）；证据链校验 ✓（报告未被篡改）；⚠ 证据链校验失败：报告已被篡改；证据链不完整；(无正文)

### `engine/PharProbe.java`  (138 行, 7.2 KB)

- 函数：MARKER、MAX_FILES、probe、head、curveBytes、scan、data、build、where、isSpace、leU32、Result、app
- 中文：头部；字节；全文均匀采样（偏移不对应原文件）

### `MainActivityKt$ForensicTerminalScreen$4$1$2$53$1$1.java`  (137 行, 8.3 KB)
- 中文：> 报告读取成功（证据链校验 ✓ 未被篡改）；> ⚠ 报告已被篡改（TAIL-HASH 不匹配），以下正文仅供参考；> 报告读取成功（未发现 TAIL-HASH）；> 报告中未找到可读正文；可用 [n] 校验完整性查看证据链结论；BEF 报告

### `NavItem.java`  (128 行, 8.3 KB)

- 函数：route、label、icon、getRoute、getLabel、getIcon、Home、Python、Forensic、Media、Quiz、Companion、app
- 中文：桌面；序列法医；媒体捕获；逆向题库

### `MainActivityKt$ForensicTerminalScreen$1$1$result$1.java`  (126 行, 7.2 KB)

- 函数：step、total、name

### `ComposableSingletons$MainActivityKt.java`  (121 行, 7.0 KB)
- 中文：Python 练习器；逆向题库

### `engine/library/KnowledgeEntry.java`  (115 行, 6.5 KB)

- 函数：name、exts、type、specificity、magic、sourceFormat、detail、batch、kind、extsNote、getId、getName、getExts、getType、getSpecificity、getMagic、getSourceFormat、getDetail、getBatch、getKind、getExtsNote、primaryExt、getPrimaryExt、app

### `MainActivityKt$ForensicTerminalScreen$enterItem$1.java`  (110 行, 6.6 KB)

### `engine/library/ConclusionLibrary.java`  (110 行, 7.3 KB)

- 函数：value、undetermined、getUndetermined、insufficient、getInsufficient、load、yamlText、size、Undetermined、Insufficient、app

### `MediaCaptureScreenKt$MediaCaptureScreen$flyOnce$1.java`  (105 行, 5.0 KB)

### `MainActivityKt$ForensicTerminalScreen$2$1.java`  (100 行, 4.9 KB)

### `MainActivityKt$ForensicTerminalScreen$enterItem$2.java`  (100 行, 5.5 KB)
- 中文：> 文件读取失败

### `MainActivityKt$TerminalSpinner$1$1.java`  (95 行, 4.5 KB)

### `MainActivityKt$ForensicTerminalScreen$decryptTkrx$1$result$1.java`  (94 行, 4.7 KB)

### `MainActivityKt$ForensicTerminalScreen$doExport$1.java`  (89 行, 4.7 KB)

### `engine/AnalyzerContext.java`  (86 行, 4.8 KB)

- 函数：head、tail、centralDir、size、fileName、ext、level、containerCategory、entryCategory、topType、getHead、getTail、getCentralDir、getSize、getFileName、getExt、getLevel、getContainerCategory、getEntryCategory、getTopType、app

### `engine/EvidenceBlock.java`  (85 行, 4.5 KB)

- 函数：analyzerId、signalId、title、risk、scope、where、finding、offset、note、source、getAnalyzerId、getSignalId、getTitle、getRisk、getScope、getWhere、getFinding、getOffset、getNote、getSource、app

### `MainActivityKt$ForensicTerminalScreen$refreshList$1.java`  (84 行, 4.4 KB)

### `MainActivityKt$ForensicTerminalScreen$4$1$2$53$1$1$bytes$1.java`  (83 行, 3.9 KB)

### `MainActivityKt$ForensicTerminalScreen$enterItem$2$r$1.java`  (80 行, 4.0 KB)

### `engine/DispatchResult.java`  (80 行, 4.8 KB)

- 函数：blocks、ran、gatedOut、unimplemented、uncovered、families、getBlocks、getRan、getGatedOut、getUnimplemented、getUncovered、getFamilies、risky、getRisky、empty、getEmpty、app

### `MainActivityKt$ForensicTerminalScreen$3$1.java`  (77 行, 4.6 KB)

### `MainActivityKt$ForensicTerminalScreen$treeLauncher$1$1$1.java`  (77 行, 3.8 KB)

### `DeclareSection.java`  (76 行, 3.9 KB)

- 函数：title、body、getTitle、getBody、component1、component2、copy、equals、other、hashCode、toString、app

### `MainActivityKt$ForensicTerminalScreen$1$1.java`  (76 行, 4.2 KB)

### `MainActivityKt$ForensicTerminalScreen$4$1$2$54$1$1$sample$1.java`  (63 行, 3.3 KB)

### `MediaCaptureScreenKt$MediaCaptureScreen$6$1.java`  (61 行, 3.1 KB)

### `MainActivityKt$ForensicTerminalScreen$enterItem$3$sample$1.java`  (60 行, 3.1 KB)

### `engine/agst/FamilyHit.java`  (60 行, 2.9 KB)

- 函数：fileId、fileName、jaccard、sharedFps、totalFps、getFileId、getFileName、getJaccard、getSharedFps、getTotalFps、band、getBand、app
- 中文：同源/同批次；同家族；弱关联

### `MainActivityKt$ForensicTerminalScreen$enterItem$3$visible$1.java`  (58 行, 3.0 KB)

### `engine/agst/AgstScale.java`  (58 行, 3.1 KB)

- 函数：blockSize、totalBlocks、uniqueBlocks、repetitionRatio、topRepeatCount、peakLag、peakStrength、getBlockSize、getTotalBlocks、getUniqueBlocks、getRepetitionRatio、getTopRepeatCount、getPeakLag、getPeakStrength、app

### `MainActivityKt$ForensicTerminalScreen$enterItem$3$result$1.java`  (52 行, 2.7 KB)

### `MainActivityKt$ForensicTerminalScreen$4$1$2$54$1$1$result$1.java`  (49 行, 2.5 KB)

### `engine/agst/BlockStat.java`  (42 行, 2.2 KB)

- 函数：index、fingerprint、count、label、getIndex、getFingerprint、getCount、getLabel、app

### `engine/library/KnowledgeHit.java`  (38 行, 2.3 KB)

- 函数：entry、viaExt、viaMagic、getEntry、getViaExt、getViaMagic、app

### `MediaCaptureScreenKt$MediaCaptureScreen$resolveWithFallback$1.java`  (36 行, 2.0 KB)

### `MainActivity.java`  (26 行, 1.7 KB)

- 函数：onCreate、savedInstanceState、app

### `engine/agst/ChunkLabel.java`  (24 行, 1.1 KB)

- 函数：HEADER、PERIODIC、DATA、PADDING、app

### `engine/agst/ModeGuess.java`  (23 行, 1.1 KB)

- 函数：BLOCK_ALIGNED、STREAM_LIKE、UNKNOWN、app

### `engine/Analyzer.java`  (19 行, 1.4 KB)

- 函数：getId、analyze、ctx、dict、coveredIds、app

### `BuildConfig.java`  (12 行, 0.4 KB)
