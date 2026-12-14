# 작심사일

스스로 정한 목표를 매일 체크하고, 그 기록을 XP와 레벨로 쌓는 디스코드 봇입니다.
작심삼일을 넘어 하루 더 가자는 뜻으로 지은 이름입니다.

> 개발 중입니다. 2026년 12월 말 지인 대상 베타(v0.1.0)를 목표로 하고 있습니다.

## 기술 스택
Java 25 · Spring Boot 4.2 · JDA 6.7 · MySQL 8.4 · Flyway · Testcontainers · Docker Compose

## 문서
- [결정 기록](docs/decisions): 기술·설계를 왜 그렇게 골랐는지
- [피드백 기록](docs/feedback): 사용자 피드백과 반영 여부
- [AGENTS.md](AGENTS.md): 이 저장소의 개발 규칙(AI 도구 사용 포함)

## 로컬 실행
Docker가 실행 중이어야 합니다.

```bash
./gradlew bootRun   # Docker Compose로 MySQL이 함께 뜹니다
./gradlew test      # Testcontainers로 테스트용 MySQL을 띄웁니다
```
