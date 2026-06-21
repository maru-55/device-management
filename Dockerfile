FROM eclipse-temurin:17-jdk-jammy AS build
WORKDIR /app
COPY . .
# jarファイルをビルド（テストをスキップ）
RUN ./gradlew bootJar -x test

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
# ビルドしたjarファイルをコピー
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
