[방법 A] Android Studio
 1) Android Studio > Open > 이 폴더 선택 > Sync 완료 대기
 2) Build > Build APK(s)
 3) app/build/outputs/apk/debug/app-debug.apk 생성

[방법 B] GitHub Actions (설치 불필요)
 1) GitHub에 새 저장소를 만들고 이 폴더 내용을 전부 업로드(.github 폴더 포함)
 2) Actions 탭 > Build APK 실행 완료 대기
 3) 실행 결과 하단 Artifacts의 FlashToggle-apk 다운로드 (zip 안에 app-debug.apk)

폰에서 APK 설치 시 '출처를 알 수 없는 앱 설치 허용' 필요.
