# 1단계: 빌드된 결과물을 실행할 가벼운 환경(JRE) 선택
# 실행 전용이므로 용량이 큰 JDK 대신 JRE를 사용하여 이미지 크기를 줄입니다.
FROM eclipse-temurin:21-jre-alpine

# 2단계: 작업 디렉토리 생성
WORKDIR /app

# 3단계: 빌드된 JAR 파일을 컨테이너 내부로 복사
# 빌드 시 생성되는 여러 파일 중 실행용 JAR 하나만 골라서 복사합니다.
# (파일 이름이 다를 수 있으니 와일드카드를 사용합니다.)
COPY ./build/libs/*-SNAPSHOT.jar app.jar

# 4단계: 컨테이너가 사용할 포트 명시 (문서화 용도)
EXPOSE 8080

# 5단계: 실행 명령어 설정
# 스프링 부트 앱은 실행 시 많은 메모리를 먹으므로 JVM 옵션을 살짝 추가해주는 것이 좋습니다.
ENTRYPOINT ["java", "-jar", "-Duser.timezone=Asia/Seoul", "/app/app.jar"]