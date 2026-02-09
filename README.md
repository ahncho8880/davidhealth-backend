# David Health Backend

David Health 홈페이지의 **문의 접수 및 메일 발송**을 담당하는 백엔드 서버입니다.

## 기술 스택

- Java 21
- Spring Boot 4.0.2
- Spring Mail (Gmail SMTP)
- Thymeleaf (메일 HTML 템플릿 엔진)
- Gradle

## 프로젝트 구조

```
src/main/java/com/example/demo/
├── DemoApplication.java                         # 애플리케이션 엔트리포인트
├── controller/api/v1/
│   ├── ContactController.java                   # 문의 접수 API 컨트롤러
│   └── CustomerServiceController.java           # CS 컨트롤러 (예비)
├── dto/
│   └── ContactRequest.java                      # 문의 요청 DTO (record)
└── service/
    └── MailService.java                         # 메일 발송 서비스

src/main/resources/
├── application.properties                       # 애플리케이션 설정
├── templates/mail/contact.html                  # 문의 메일 HTML 템플릿
└── static/
    ├── images/logo.png, logo.svg                # 메일 인라인 로고 이미지
    └── fonts/pretendard/                        # Pretendard 웹폰트
```

## API 명세

### POST `/api/v1/contact/submit`

홈페이지 문의를 접수하고 담당자에게 메일을 발송합니다.

**CORS**: `https://davidhealth-next.vercel.app`

**Request Body** (JSON)

```json
{
  "name": "홍길동",
  "email": "user@example.com",
  "type": "제품 문의",
  "message": "데이비드헬스 서비스에 대해 알고 싶습니다."
}
```

**Response**

- 성공 (200)
```json
{ "message": "문의가 정상적으로 접수되었습니다." }
```

- 실패 (500)
```json
{ "message": "문의 접수 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요." }
```

### GET `/api/v1/contact/preview`

메일 템플릿을 브라우저에서 미리보기합니다. (개발용)

## 메일 발송 기능

- Gmail SMTP를 통해 HTML 메일 발송
- Thymeleaf 기반 HTML 템플릿 (`templates/mail/contact.html`)
- 로고 이미지 인라인 첨부 (`cid:logo`)
- 메일 제목 형식: `[홈페이지 문의] {이름} - {문의유형}`
- Reply-To 헤더에 문의자 이메일 자동 설정

## 환경변수 설정

`.env.example`을 `.env`로 복사한 뒤 값을 설정합니다.

```
MAIL_USERNAME=송신용_Gmail_계정
MAIL_PASSWORD=앱_비밀번호
MAIL_FROM=발신_이메일_주소
MAIL_TO=수신_이메일_주소(담당자)
```

## 커밋 히스토리

```
2f73e09 크로스오리진 최종
94c7027 크로스오리진 변경
79d49ab 크로스오리진 추가
13abaf1 submit 메일 전송 에러 처리 추가
3c2fd64 민감 정보 환경변수 분리
06d2120 mail HTML 추가
ae484ee mail service
2e58862 Initial commit
```

## 실행 방법

```bash
# 환경변수 파일 생성
cp .env.example .env
# .env 파일에 실제 값 입력

# 빌드 및 실행
./gradlew bootRun
```
