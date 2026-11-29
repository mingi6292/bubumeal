# UI 테스트 기반 설계

2026-11-29, 사용자 승인("ui-test 진행해줘").

## 목표

화면을 실제로 그려 눌러 보는 테스트 기반을 만든다. 지금 테스트에는 화면을 그리는 것이 하나도 없다.
첫 테스트는 GitHub 이슈 #5에서 넘어온 항목으로, 버튼을 빠르게 두 번 눌러도 같은 화면이 두 번 쌓이지 않는지 확인하는 회귀 테스트다.

## 방식

Compose UI 테스트 + Robolectric. 기존 `:shared:testAndroidHostTest` 명령과 CI(`.github/workflows/ci.yml`)에서 그대로 돈다.

제외한 안:
- 에뮬레이터(기기) 테스트: CI가 느리고 복잡해진다.
- 테스트 전용 desktop 타깃: 실제 앱에 없는 플랫폼을 관리해야 한다.

## 설계

- 테스트 의존성만 추가하고 앱 동작은 바꾸지 않는다. 버전은 `gradle/libs.versions.toml`에서 관리한다.
- 테스트는 `shared/src/androidHostTest`에 둔다(iOS에서는 실행되지 않는다).
- `AppNavHost`를 띄워 연타를 재현한다. 보호 코드(`navigateFrom`의 RESUMED 확인 등)를 잠시 빼면 테스트가 실패하는지 확인한 뒤 되돌린다.
- Robolectric이 SDK 37을 지원하지 않으면 테스트만 낮은 SDK로 돌린다.

## 참고

- `navigateFrom`은 `navigation/AppNavHost.kt`의 private 함수다. `AppNavHost(container, navController)`이고 시작 화면은 `LoginRoute`다.
- `AppContainer`는 `platformSocialLogin()`을 직접 쓰며, 로그인 키가 없으면 가짜다.
- 한 프레임 안에서 연타를 재현하려면 테스트 시계(`mainClock.autoAdvance`) 제어가 필요할 수 있다.
- Compose Multiplatform 1.12.2, AGP 9.1.1, Kotlin 2.4.21. `withHostTest`는 `isIncludeAndroidResources = true`.
