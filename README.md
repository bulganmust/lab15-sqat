# Лаборатори №15 — Git workflow, PR review ба CI

**Хичээл:** F.CSA313 Программ хангамжийн чанарын баталгаа ба тест

**Оюутан:** Ж.Булган

**Оюутны код:** B232270062

**GitHub:** https://github.com/bulganmust/lab15-sqat

## Ажиллах орчин

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)
[1mApache Maven 3.9.12[m
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.33.1-microsoft-standard-wsl2", arch: "amd64", family: "unix"

```

## 1. Branch protection

- Main branch хамгаалагдсан.
- Pull Request заавал ашиглана.
- Required status check: build.
- Ганцаарчилсан self-review ашигласан.

Шууд push хийхэд GH013 алдаа гарсан.

> Changes must be made through a pull request.

> Required status check "build" is expected.

[Бодит нотолгоо](results/direct-push-rejected.txt)

## 2. PR #1 — Multiply, Divide

Calculator класст multiply болон divide функц нэмсэн.
Тэгээр хуваах үед IllegalArgumentException шиднэ.

| Үзүүлэлт | Starter | PR #1 | Review дараа |
|---|---:|---:|---:|
| JUnit tests | 4 | 10 | 14 |
| Failures | 0 | 0 | 0 |
| Checkstyle | 0 | 0 | 0 |
| Coverage gate | PASS | PASS | PASS |

- Initial commit: 652ceb0
- Review fix: 9704a86
- Review documentation: 0838fee
- Merge commit: a1d0651

[PR #1](https://github.com/bulganmust/lab15-sqat/pull/1)

## 3. Code review

| Олдвор | Checklist чиглэл | Авторын шийдвэр |
|---|---|---|
| Сөрөг тоон хуваалтын тест дутуу | Correctness, Tests | Сөрөг хүртвэр болон хуваарийн тест нэмсэн |
| Exception шалгалт | Tests | Төрөл болон мессежийг шалгасан |
| Хоёр сөрөг тооны үржвэр | Tests | multiplyTwoNegatives нэмсэн |
| Тэг хүртвэрийн хуваалт | Tests | divideZeroDividend нэмсэн |
| Integer overflow | Correctness | Тусгай шаардлагагүй тул Java стандарт зан төлөвийг хадгалсан |

Хоёр inline review comment нийтэлж, засвар хийсний
дараа conversation-уудыг resolved болгосон.

AI review нь хараат бус хүний review биш тул
self-review-тэй хамтатган ашигласан.

- [Review checklist](results/review-checklist-pr1.md)
- [AI review](results/ai-review-pr1.md)
- [AI review comparison](results/ai-review-comparison.md)
- [Review test results](results/mvn-verify-pr1-reviewed.txt)

## 4. PR #2 — CI чанарын хаалгууд

[PR #2](https://github.com/bulganmust/lab15-sqat/pull/2)

### Commit 1 — Checkstyle RED

Commit: 98fa232

- MethodName: Percent_Of нэршил буруу.
- NeedBraces: if нөхцөл хаалтгүй.
- WhitespaceAround: үржих болон хуваах операторын зайгүй.

> You have 6 Checkstyle violations.

> BUILD FAILURE

Checkstyle нь Maven lifecycle-ийн validate шатанд
унасан тул JUnit болон JaCoCo ажиллаагүй.

[Checkstyle RED log](results/pr2-1-checkstyle.txt)

### Commit 2 — JaCoCo RED

Commit: e0ce65e

Кодын хэв маягийг зассан боловч тест нэмээгүй.

> You have 0 Checkstyle violations.

> Tests run: 14, Failures: 0, Errors: 0, Skipped: 0

> Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80

> BUILD FAILURE

70 хувийн хамралт 80 хувийн босгыг хангаагүй.

[JaCoCo RED log](results/pr2-2-coverage.txt)

### Commit 3 — GREEN

Commit: 8ea6427

percentOf функцэд дөрвөн шинэ тест нэмсэн:
энгийн хувь, тэг хуваарь, бутархай хувь, тэг хүртвэр.

> You have 0 Checkstyle violations.

> Tests run: 18, Failures: 0, Errors: 0, Skipped: 0

> All coverage checks have been met.

> BUILD SUCCESS

[GREEN log](results/pr2-3-green.txt)

| Шалгалт | Commit 1 | Commit 2 | Commit 3 |
|---|---|---|---|
| Checkstyle | FAIL: 6 | PASS: 0 | PASS: 0 |
| JUnit | Ажиллаагүй | 14/14 | 18/18 |
| JaCoCo | Ажиллаагүй | FAIL: 70% | PASS |
| CI | RED | RED | GREEN |

Merge commit: 25938b1

## 5. Дахин ажиллуулах команд

    mvn -B clean verify

## 6. Дүгнэлт

Энэхүү лабораториор Git workflow, Pull Request, code review болон CI процессыг бодитоор хэрэгжүүлсэн.
Code review нь CI дангаараа илрүүлэхгүй тестийн дутагдлыг олоход тусалсан.
Checkstyle нь кодын хэв маягийн зургаан зөрчлийг илрүүлсэн.
JaCoCo нь бүх тест амжилттай байсан ч 70 хувийн хамралт хангалтгүйг илрүүлсэн.
Дөрвөн шинэ тест нэмснээр нийт 18 тест амжилттай болж бүх чанарын хаалгыг давсан.
Branch protection нь шалгалт амжилтгүй өөрчлөлтийг main салбарт нэгтгэхээс хамгаалсан.
Жижиг PR, түргэн эргэлтийн зарчим нь алдааг тусгаарлан илрүүлж засахад үр дүнтэй байлаа.
Цаашид энэ процессыг курсын болон багийн төслүүддээ ашиглана.
