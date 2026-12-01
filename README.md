# Percepta — Aplicativo Android

Aplicativo Android da Percepta. Ajuda jovens a refletir sobre como postura e roupa podem ser percebidas em diferentes situações, com orientações práticas e sem julgamentos.

## Funcionalidades

- Preparação por contexto e objetivo.
- Captura de imagem e envio para análise.
- Exibição de resultados e sugestões de pequenos ajustes.
- Missões e acompanhamento da evolução.

## Tecnologias

- Kotlin
- Android
- Jetpack Compose

## Como executar

1. Instale o Android Studio e o Android SDK exigido pelo projeto.
2. Abra no Android Studio a pasta raiz do projeto (a que contém os arquivos Gradle) e aguarde a sincronização.
3. Selecione um emulador ou conecte um dispositivo Android com a depuração USB habilitada.
4. Execute a configuração `app` pelo botão **Run** do Android Studio. Se solicitado, permita o acesso à câmera.

Também é possível compilar pelo terminal, na raiz do projeto, se o Gradle Wrapper estiver disponível:

```bash
./gradlew assembleDebug
```

## Conexão com a API

A URL da API está definida em `data/remote/ApiClient.kt`, na constante `BASE_URL`. Confira se ela aponta para uma API em execução e mantenha o caminho `/api/` no final.

- Para usar a API publicada, configure a URL pública correspondente.
- Para acessar uma API executada na máquina host pelo emulador Android, use `http://10.0.2.2:<porta>/api/` e substitua `<porta>` pela porta configurada na API.
- Em um dispositivo físico, use o endereço IP da máquina host na mesma rede, além da porta da API.

A API precisa estar acessível antes de testar os fluxos de análise. As versões de SDK e Gradle são as definidas nos arquivos de build do projeto.
