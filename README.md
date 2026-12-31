# 미니 WMS API

![Java](https://img.shields.io/badge/Java-21-007396?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.4-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

Spring Boot로 만드는 주문·재고·출고 관리 시스템입니다. (개발 중)

## 구현 기능
- [x] 주문 등록 / 목록 조회
- [x] 입력값 검증
- [ ] 주문 단건 조회 / 수정 / 삭제
- [ ] 상품, 재고 관리
- [ ] 출고 처리 및 재고 동시 차감 방지
- [ ] React 화면

## API
| Method | URL | 설명 |
|---|---|---|
| GET | `/api/orders` | 주문 목록 조회 |
| POST | `/api/orders` | 주문 등록 |

## 구조
Controller → Service → Repository(JPA) → MySQL

## 실행 방법
1. MySQL에 `wms_portfolio` DB와 `wms` 계정을 만듭니다.
2. 프로젝트 최상위 폴더에 `db-secret.properties`를 만듭니다.
   ```properties
   DB_PASSWORD=비밀번호
   ```
3. 실행합니다.
   ```
   gradlew.bat bootRun
   ```