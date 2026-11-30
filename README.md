# 초급프로젝트 일반 분반 11주차 실습 과제

## 실습 목적

이 실습의 목적은 Java로 Singleton 패턴을 구현하고, 하나의 클래스에서 객체가 하나만 생성되는지 확인하는 것입니다. 두 개의 참조 변수가 같은 객체를 가리키는지 `==` 연산자로 비교하고, 한 참조에서 변경한 카운터 값이 다른 참조에서도 보이는지 확인했습니다.

## 개발 환경

- 언어: Java
- JDK: Java 25.0.2 LTS
- 운영체제: Windows 10 Home
- Git: 2.55.0.windows.3

## 프로젝트 폴더 구조

```text
Singleton/
├── src/
│   ├── Singleton.java
│   └── Main.java
├── docs/
│   ├── report.md
│   └── screenshots/
│       ├── 01-environment.png
│       ├── 02-singleton.png
│       ├── 03-main.png
│       └── 04-execution.png
├── .gitignore
└── README.md
```

## Singleton 패턴 구현 및 동작 원리

Singleton 클래스의 인스턴스는 `private static Singleton instance`라는 참조 변수에 보관되며, 객체가 아직 만들어지지 않은 처음에는 참조 변수의 기본값인 `null`을 가리킵니다. 생성자에 `private`을 붙였기 때문에 클래스 외부에서는 `new Singleton()`을 직접 호출할 수 없고, 객체를 사용하려면 외부에 공개된 정적 메서드인 `getInstance()`를 통해 요청해야 합니다. `getInstance()`는 먼저 `instance == null`인지 확인하고, 정말 객체가 없을 때만 `new Singleton()`으로 한 번 생성한 뒤 그 객체를 `instance`에 저장합니다. 다음 요청부터는 `instance`가 더 이상 `null`이 아니므로 `new`를 다시 실행하지 않고, 이미 저장된 객체의 참조를 그대로 반환하여 같은 인스턴스를 재사용합니다. 실제 실행에서 `first == second`가 `true`로 출력되었고, `first.increment()`로 변경한 카운터가 `second.getCount()`에서도 `1`로 출력되었으므로 두 변수가 서로 다른 객체가 아니라 하나의 객체와 그 상태를 함께 사용한다고 설명할 수 있습니다.

## 컴파일 및 실행 방법

프로젝트 루트에서 PowerShell을 열고 다음 명령을 실행합니다.

```powershell
javac -encoding UTF-8 -d out src\Singleton.java src\Main.java
java -cp out Main
```

## 실제 실행 결과

```text
Same instance: true
Initial first count: 0
Initial second count: 0
First count after increment: 1
Second count after increment: 1
Shared state: true
```

## 검증 결과

- `first == second`의 결과가 `true`이므로 두 변수가 동일한 객체를 참조합니다.
- `first.increment()` 호출 후 `first`의 카운터가 `1`이 되었습니다.
- `second.getCount()`도 `1`을 반환하므로 상태가 공유됩니다.
- 검증 조건이 만족되지 않으면 `IllegalStateException`이 발생하도록 작성했습니다.
- 실제 실행 결과에서 `Shared state: true`가 출력되어 상태 공유가 정상적으로 확인되었습니다.

## 실행 결과 캡처

![개발 환경 확인](docs/screenshots/01-environment.png)

Java, javac, Git 버전을 확인한 화면입니다.

![Singleton 클래스 구현](docs/screenshots/02-singleton.png)

`Singleton.java`의 private 생성자, static 인스턴스 필드, `getInstance()` 및 카운터 메서드를 확인할 수 있습니다.

![Main 클래스 구현](docs/screenshots/03-main.png)

두 Singleton 참조를 비교하고 카운터 공유를 검증하는 `Main.java` 코드입니다.

![실행 결과](docs/screenshots/04-execution.png)

실행 결과에서 동일 인스턴스와 상태 공유가 모두 `true`로 확인됩니다.
