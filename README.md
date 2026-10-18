# Frontend do Percepta

Aplicativo Android do Percepta, feito com Kotlin e Jetpack Compose.

Este README e um guia para quem esta chegando no projeto. A ideia e explicar
onde cada coisa fica e como criar uma nova pagina sem precisar entender todo o
aplicativo de uma vez.

## 1. Comece por aqui

O aplicativo abre nesta ordem:

```text
Termo
  -> Preparacao
  -> Processamento
  -> Resultado
  -> Comparacao
```

- **Termo:** apresenta o consentimento.
- **Preparacao:** coleta objetivo, contexto e foto.
- **Processamento:** envia a analise para o backend.
- **Resultado:** mostra o resultado recebido.
- **Comparacao:** compara o resultado atual com uma analise anterior.

Ao procurar uma pagina, comece em `ui/screens/`. Cada pagina tem sua propria
pasta. Depois, confira `ui/navigation/PerceptaNavHost.kt` para descobrir como
ela entra no fluxo.

## 2. Como executar

### Pelo Android Studio

1. Abra a pasta do projeto no Android Studio.
2. Aguarde a sincronizacao do Gradle.
3. Inicie um emulador Android.
4. Clique em **Run**.

O aplicativo usa o backend em:

```text
http://10.0.2.2:8080/
```

No emulador, `10.0.2.2` representa o computador que esta executando o
backend. Para testar em um celular fisico, altere temporariamente
`BASE_URL` em `data/remote/ApiClient.kt` para o IP do computador na rede.
Nao envie essa alteracao local para a branch principal.

Enquanto o backend nao estiver disponivel, algumas paginas podem aparecer como
telas provisórias.

## 3. Mapa do projeto

```text
app/src/main/
├─ java/com/example/front_proa_percepta/
│  ├─ MainActivity.kt
│  ├─ PerceptaApp.kt
│  ├─ data/
│  │  ├─ local/       dados salvos no aparelho
│  │  ├─ model/       classes que representam os dados
│  │  └─ remote/      comunicacao com o backend
│  └─ ui/
│     ├─ components/  componentes reutilizados
│     ├─ navigation/  rotas e ligacao entre paginas
│     ├─ screens/     paginas do aplicativo
│     └─ theme/       cores, fontes e tema global
└─ res/
   ├─ drawable/       imagens e recursos visuais
   └─ xml/            configuracoes do Android
```

### Arquivos principais

- `MainActivity.kt` apenas inicia o Compose. Normalmente nao precisa ser
  alterado.
- `PerceptaApp.kt` aplica o tema e inicia a navegacao.
- `ui/navigation/PerceptaNavHost.kt` registra as paginas e define para onde
  cada acao leva.
- `ui/navigation/Rotas.kt` guarda os nomes das rotas.
- `ui/components/` e para componentes usados por mais de uma pagina.
- `data/remote/PerceptaApi.kt` define as chamadas do backend.
- `data/model/` contem os modelos usados nessas chamadas.

## 4. Como criar uma pagina nova

### Passo 1: crie a pasta da pagina

Use um nome curto e em minusculas dentro de `ui/screens/`:

```text
ui/screens/minha_pagina/
```

Na pratica, o projeto usa nomes sem acentos, como `preparacao`, `feedback` e
`reavaliar`.

### Passo 2: crie o composable da pagina

Comece com um arquivo `MinhaPaginaScreen.kt`:

```kotlin
package com.example.front_proa_percepta.ui.screens.minha_pagina

import androidx.compose.runtime.Composable

@Composable
fun MinhaPaginaScreen(
    onAvancar: () -> Unit
) {
    // Monte a interface com componentes do Compose.
}
```

A `Screen` deve cuidar principalmente da interface. Se a pagina tiver estado
ou regras de negocio, coloque isso em um `MinhaPaginaViewModel`, na mesma
pasta, em vez de concentrar tudo no composable.

### Passo 3: crie a rota

Adicione o nome da rota em `ui/navigation/Rotas.kt`:

```kotlin
const val MINHA_PAGINA = "minha_pagina"
```

### Passo 4: ligue a pagina na navegacao

Adicione um `composable` em `ui/navigation/PerceptaNavHost.kt`:

```kotlin
composable(Rotas.MINHA_PAGINA) {
    MinhaPaginaScreen(
        onAvancar = {
            navController.navigate(Rotas.RESULTADO)
        }
    )
}
```

Depois, chame `navController.navigate(Rotas.MINHA_PAGINA)` no botao ou na
acao que deve abrir a nova pagina.

Se a pagina for a primeira do aplicativo, altere `startDestination`. Se ela
for parte do fluxo de analise, coloque-a dentro do bloco
`navigation(route = Rotas.GRAFO_ANALISE)`.

### Passo 5: adicione os recursos visuais

- Imagens e drawables ficam em `app/src/main/res/drawable/`.
- Textos reutilizados pelo aplicativo devem ficar em
  `app/src/main/res/values/strings.xml`.
- Evite colocar imagens ou componentes de uma pagina dentro de
  `ui/components/` se eles nao forem reutilizados.

### Passo 6: teste a pagina

Verifique no emulador:

- se a pagina abre pela rota esperada;
- se os botoes levam para o lugar correto;
- se o botao de voltar funciona;
- se teclado, rolagem e tamanhos diferentes nao quebram o layout;
- se os estados de carregamento, sucesso e erro aparecem corretamente.

Testes de interface ficam em:

```text
app/src/androidTest/java/com/example/front_proa_percepta/
```

## 5. Estado e comunicacao entre paginas

Uma pagina simples pode manter seu estado local com `remember`. Para estados
maiores ou que precisam sobreviver a mudancas de configuracao, use um
ViewModel na pasta da pagina.

As paginas de Preparacao, Processamento, Resultado e Comparacao compartilham
o `AnaliseFlowViewModel`. Ele guarda:

- `formulario`: objetivo, contexto e foto da analise;
- `resultado`: resposta recebida do backend.

O fluxo compartilhado funciona assim:

1. Preparacao atualiza o formulario e chama `onEnviar()`.
2. Processamento le o formulario, chama a API e salva o resultado.
3. Resultado le o resultado salvo no fluxo.
4. Comparacao usa o resultado atual e os dados guardados no aparelho.

Se uma nova pagina precisar desses mesmos dados, receba o `flow` como
parametro e obtenha-o no `PerceptaNavHost.kt` usando o mesmo grafo
`Rotas.GRAFO_ANALISE`. Nao crie outro `AnaliseFlowViewModel` para cada pagina.

## 6. Backend e dados

- Use `data/model/` para modelos que representam o JSON.
- Use `data/remote/PerceptaApi.kt` para declarar novas rotas da API.
- Use `data/remote/ApiClient.kt` para configurar o cliente HTTP.
- Use `data/local/` para dados que precisam ser guardados no aparelho.

Antes de alterar modelos compartilhados ou a API, confirme o formato do JSON
com o backend. Mudancas nesses arquivos podem afetar varias paginas.

## 7. Regras de convivencia

Cada pagina deve ter sua propria pasta em `ui/screens/`. Componentes usados
por uma unica pagina ficam nessa pasta; componentes usados por varias paginas
vao para `ui/components/`.

Avise o time antes de alterar estes arquivos compartilhados:

- `ui/navigation/Rotas.kt`
- `ui/navigation/PerceptaNavHost.kt`
- `ui/components/*`
- `ui/theme/*`
- `data/model/*`
- `data/remote/PerceptaApi.kt`
- `app/build.gradle.kts`
- `gradle/libs.versions.toml`
- `AndroidManifest.xml`

Mantenha o pull request focado na pagina ou no fluxo que voce esta
implementando. Evite misturar uma mudanca visual global com uma nova
funcionalidade.

## 8. Antes de abrir o pull request

Execute o build de debug:

```powershell
.\gradlew.bat :app:assembleDebug
```

Confira tambem se:

- arquivos locais como `local.properties`, `.idea/` e `build/` nao foram
  adicionados;
- nao ha chaves, senhas ou tokens no commit;
- a nova pagina esta ligada a uma rota;
- o fluxo principal continua abrindo;
- o README ou os testes foram atualizados quando necessario.
