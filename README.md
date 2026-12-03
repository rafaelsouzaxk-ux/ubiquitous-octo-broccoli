# NEXUS REBOOT X — ANDROID POCKET MINI

Projeto Android criado do zero como base nativa de um launcher gamer. Não reutiliza a interface nem o código compilado do `tvhome.apk`.

## Identidade
- Cartoon cyberpunk futurista, azul-cobalto, ciano, verde-lima e branco.
- Painéis arredondados, grade voxel desenhada em Canvas e navegação inferior.
- Nome: NEXUS REBOOT X — ANDROID POCKET MINI.

## Módulos implementados nesta base
- Tela inicial com arte procedural e atalhos.
- Listagem de aplicativos instalados e abertura por toque.
- Biblioteca de jogos experimental baseada em nomes de apps.
- Temas visuais persistindo a seleção.
- Diagnóstico com bateria, uso de memória do processo, versão Android e tipo de rede.
- Workflow GitHub Actions para compilar APK debug.

## Limites técnicos transparentes
- A classificação de jogos por nome é heurística e não identifica todos os jogos.
- O monitor mostra leituras disponíveis à aplicação, não mede FPS real de outros jogos nem temperatura de hardware.
- Efeitos visuais atuam dentro do launcher; não aplicam shader global ao sistema ou a outros aplicativos.
- Controles Wi-Fi/Bluetooth/brilho ainda não são alterados diretamente, pois Android restringe essas ações.
- A tela inicial usa a arte de conceito em `app/src/main/res/drawable-nodpi/nexus_concept.png` quando o recurso está presente; outras telas são nativas.

## Compilar pelo GitHub
1. Crie um repositório novo.
2. Envie todo o conteúdo desta pasta para a raiz do repositório, incluindo `.github`.
3. Abra Actions e execute **Build NEXUS REBOOT X APK**.
4. Baixe o artefato `NEXUS-REBOOT-X-debug-apk` após o workflow terminar com sucesso.

## Ambiente
- Android Gradle Plugin 8.7.3
- JDK 17
- compileSdk 35 / minSdk 23
- Java nativo, sem dependências externas de UI
