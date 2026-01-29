[예시가 있는 벨로그 글](https://velog.io/@kimnahee1529/Android-Navigation3)
### 1. Key(=Route)
화면을 식별하기 위한 값

Nav3 : object / data class 같은 타입 기반 key

Nav2 : 문자열 route

### 2. backStack(상태)
현재 히스토리 스택

Nav3(예제 기준) : mutableStateListOf

Nav2 : NavController 내부 back stack

### 3. Host(UI)
Nav3 : NavDisplay

Nav2 : NavHost

### 4. Key → UI 매핑
Nav3(예제 기준) : entryProvider

Nav2 : composable(route)
