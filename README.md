# Hard Day

```mermaid
stateDiagram-v2
    [*] --> Greetings 
    Greetings --> LoginScreen: no token
    Greetings --> Info: token
    Info --> LoginScreen: forbidden
    Info --> Work: user data
    LoginScreen --> Info: token
```