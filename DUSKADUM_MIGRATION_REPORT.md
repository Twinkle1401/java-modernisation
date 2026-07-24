# DusKaDum Migration Report

**Project:** https://github.com/Twinkle1401/java-modernisation
**Migration:** JDK 8 → JDK 17
**Build tool:** maven
**Detected JDK in config:** unknown
**Migration engine:** Heuristic (offline) fallback

## Summary

- Files analyzed: **24** (21 Java)
- Files changed: **8**
- Issues detected: **20**
- Vulnerable dependencies: **10**

### Issues by severity

| Severity | Count |
| --- | --- |
| Critical | 3 |
| High | 16 |
| Medium | 1 |

### Applied options

- javax → jakarta: yes
- Modern syntax: yes
- Update dependencies: yes
- Fix vulnerabilities: yes

## Vulnerabilities

| Package | Current | Fixed | Severity | CVEs |
| --- | --- | --- | --- | --- |
| org.apache.logging.log4j:log4j-core | 2.14.1 | 2.25.4 | critical | CVE-2021-44228, CVE-2021-44832, CVE-2021-45046, CVE-2021-45105 |
| org.springframework:spring-beans | 5.3.17 | 5.2.20.RELEASE | critical | CVE-2022-22965, CVE-2022-22970 |
| com.fasterxml.jackson.core:jackson-databind | 2.12.6 | 2.14.0 | high | CVE-2020-36518, CVE-2022-42003, CVE-2022-42004, CVE-2026-50193 |
| org.springframework.security:spring-security-core | 5.7.3 | 5.7.12 | critical | CVE-2022-31692, CVE-2023-20862, CVE-2024-22257, CVE-2024-38827 |
| com.fasterxml.jackson.core:jackson-core | 2.13.2 | 2.21.1 | high | CVE-2025-52999, GHSA-72hv-8253-57qq |
| ch.qos.logback:logback-core | 1.2.7 | 1.5.19 | high | CVE-2021-42550, CVE-2023-6378, CVE-2024-12798, CVE-2024-12801 |
| org.yaml:snakeyaml | 1.30 | 1.31 | high | CVE-2022-1471, CVE-2022-25857, CVE-2022-38749, CVE-2022-38750 |
| org.springframework:spring-expression | 5.3.20 | 6.0.7 | high | CVE-2023-20861, CVE-2023-20863, CVE-2024-38808 |
| com.google.guava:guava | 29.0-jre | 32.0.0-android | medium | CVE-2020-8908, CVE-2023-2976 |
| commons-io:commons-io | 2.6 | 2.14.0 | high | CVE-2021-29425, CVE-2024-47554 |

## Changed files

- `task-manager/src/main/java/com/hackathon/taskmanager/model/Task.java`
- `task-manager/src/main/java/com/hackathon/taskmanager/model/TeamMember.java`
- `task-manager/src/main/java/com/hackathon/taskmanager/model/Project.java`
- `task-manager/src/main/java/com/hackathon/taskmanager/controller/TaskController.java`
- `task-manager/src/main/java/com/hackathon/taskmanager/dto/TaskRequest.java`
- `task-manager/src/main/java/com/hackathon/taskmanager/dto/ProjectRequest.java`
- `task-manager/src/main/java/com/hackathon/taskmanager/controller/ProjectController.java`
- `task-manager/pom.xml` — OSS fixes: org.apache.logging.log4j:log4j-core: 2.14.1 → 2.25.4 (CVE-2021-44228, CVE-2021-44832, CVE-2021-45046); org.springframework:spring-beans: 5.3.17 → 5.2.20.RELEASE (CVE-2022-22965, CVE-2022-22970); com.fasterxml.jackson.core:jackson-databind: 2.12.6 → 2.14.0 (CVE-2020-36518, CVE-2022-42003, CVE-2022-42004); org.springframework.security:spring-security-core: 5.7.3 → 5.7.12 (CVE-2022-31692, CVE-2023-20862, CVE-2024-22257); com.fasterxml.jackson.core:jackson-core: 2.13.2 → 2.21.1 (CVE-2025-52999, GHSA-72hv-8253-57qq); ch.qos.logback:logback-core: 1.2.7 → 1.5.19 (CVE-2021-42550, CVE-2023-6378, CVE-2024-12798); org.yaml:snakeyaml: 1.30 → 1.31 (CVE-2022-1471, CVE-2022-25857, CVE-2022-38749); org.springframework:spring-expression: 5.3.20 → 6.0.7 (CVE-2023-20861, CVE-2023-20863, CVE-2024-38808); com.google.guava:guava: 29.0-jre → 32.0.0-android (CVE-2020-8908, CVE-2023-2976); commons-io:commons-io: 2.6 → 2.14.0 (CVE-2021-29425, CVE-2024-47554)

## Risks flagged

- CRITICAL — Vulnerable dependency: org.apache.logging.log4j:log4j-core@2.14.1 ((build file))
- CRITICAL — Vulnerable dependency: org.springframework.security:spring-security-core@5.7.3 ((build file))
- CRITICAL — Vulnerable dependency: org.springframework:spring-beans@5.3.17 ((build file))
- HIGH — Namespace change: javax.persistence -> jakarta.persistence (task-manager/src/main/java/com/hackathon/taskmanager/model/Project.java)
- HIGH — Namespace change: javax.persistence -> jakarta.persistence (task-manager/src/main/java/com/hackathon/taskmanager/model/Task.java)
- HIGH — Namespace change: javax.persistence -> jakarta.persistence (task-manager/src/main/java/com/hackathon/taskmanager/model/TeamMember.java)
- HIGH — Namespace change: javax.validation -> jakarta.validation (task-manager/src/main/java/com/hackathon/taskmanager/controller/ProjectController.java)
- HIGH — Namespace change: javax.validation -> jakarta.validation (task-manager/src/main/java/com/hackathon/taskmanager/controller/TaskController.java)
- HIGH — Namespace change: javax.validation -> jakarta.validation (task-manager/src/main/java/com/hackathon/taskmanager/dto/ProjectRequest.java)
- HIGH — Namespace change: javax.validation -> jakarta.validation (task-manager/src/main/java/com/hackathon/taskmanager/dto/TaskRequest.java)
- HIGH — Namespace change: javax.validation -> jakarta.validation (task-manager/src/main/java/com/hackathon/taskmanager/model/Project.java)
- HIGH — Namespace change: javax.validation -> jakarta.validation (task-manager/src/main/java/com/hackathon/taskmanager/model/Task.java)
- HIGH — Namespace change: javax.validation -> jakarta.validation (task-manager/src/main/java/com/hackathon/taskmanager/model/TeamMember.java)
- HIGH — Vulnerable dependency: ch.qos.logback:logback-core@1.2.7 ((build file))
- HIGH — Vulnerable dependency: com.fasterxml.jackson.core:jackson-core@2.13.2 ((build file))
- HIGH — Vulnerable dependency: com.fasterxml.jackson.core:jackson-databind@2.12.6 ((build file))
- HIGH — Vulnerable dependency: commons-io:commons-io@2.6 ((build file))
- HIGH — Vulnerable dependency: org.springframework:spring-expression@5.3.20 ((build file))
- HIGH — Vulnerable dependency: org.yaml:snakeyaml@1.30 ((build file))

---
_Generated by DusKaDum. LLM output is a suggestion — review before merging._