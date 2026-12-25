# Fonte de Sabedoria

Aplicativo Android 100% offline desenvolvido em **Kotlin**, **Jetpack Compose** e **Material 3** (com suporte automático a tema claro e escuro) que exibe provérbios bíblicos em português de forma aleatória e sem repetições.

## Funcionalidades

- **Base interna offline em JSON** (`app/src/main/assets/proverbios.json`, carregada com `org.json` nativo) com o **livro completo de Provérbios — todos os 915 versículos (capítulos 1 a 31)** na tradução **Bíblia Livre (BLIVRE)**, classificados nos 6 temas:
  - Sabedoria
  - Trabalho e Diligência
  - Palavras e Prudência
  - Família e Amizade
  - Integridade
  - Fé e Confiança
- **Filtro por tema** no topo com barra horizontal rolável (`Todos` selecionado por padrão).
- **Fila embaralhada por tema**: cada categoria mantém sua própria fila aleatória (nunca sequencial), garantindo que nenhum provérbio seja repetido até que todos do tema tenham sido exibidos — e evitando repetir imediatamente o último versículo ao iniciar um novo ciclo.
- **Cartão limpo e legível** com o texto em tipografia serifada, etiqueta discreta do tema e referência bíblica (ex.: `Provérbios 3:5`).
- **Ações rápidas**:
  - **Copiar**: copia texto e referência para a área de transferência com confirmação via snackbar.
  - **Compartilhar**: abre um menu rápido com duas opções: **Compartilhar Texto** (envio direto) ou **Compartilhar Imagem** (gera um cartão estilizado `1080×1350 px` via Canvas e compartilha com `FileProvider` a partir de `cacheDir`, sem exigir permissões de armazenamento).
- **Botão flutuante `+`**: sorteia o próximo provérbio da fila embaralhada do tema selecionado.

## Compilação local

Pré-requisitos: JDK 17+ e Android SDK (API 34).

```bash
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

O APK de debug será gerado em:
`app/build/outputs/apk/debug/app-debug.apk`

## Integração contínua (GitHub Actions)

O workflow [`.github/workflows/build-apk.yml`](.github/workflows/build-apk.yml) executa automaticamente a cada push na branch `main`, configurando JDK 17 e Android SDK, rodando os testes unitários, compilando o APK de debug (`./gradlew assembleDebug`) e disponibilizando-o nos **Artifacts** da execução.

## Créditos do texto bíblico

Todas as Escrituras em português citadas são da **Bíblia Livre (BLIVRE)**, Copyright © Diego Santos, Mario Sérgio, e Marco Teles, http://sites.google.com/site/biblialivre/ - fevereiro de 2018. Licença Creative Commons Atribuição 4.0 Brasil (http://creativecommons.org/licenses/by/4.0/br/). Reprodução permitida desde que devidamente mencionados fonte e autores. Fonte: eBible.org.