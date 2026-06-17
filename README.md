# 42 School Header Plugin — CLion / JetBrains IDEs

Insere automaticamente o header padrão da 42 ao criar arquivos `.c` e `.h`.

## Funcionalidades

| Feature | Descrição |
|---|---|
| 🆕 Auto-insert | Header inserido ao criar arquivo `.c` ou `.h` vazio |
| 💾 Auto-update | Timestamp `Updated:` atualizado em cada save |
| ⌨️ Alt+H | Insere ou atualiza o header manualmente |
| ⚙️ Settings | Login e email configuráveis em Settings → Tools → 42 School Header |

## Pré-requisitos

- JDK 17+
- Gradle 8+
- CLion 2024.1+ (ou qualquer IDE JetBrains compatível)

## Como compilar e instalar

### 1. Clonar/extrair o projeto

```bash
cd 42-header-plugin
```

### 2. Compilar o plugin

```bash
./gradlew buildPlugin
```

O arquivo `.zip` será gerado em:
```
build/distributions/42-header-plugin-1.0.0.zip
```

### 3. Instalar no CLion

1. Abra o CLion
2. Vá em **Settings → Plugins**
3. Clique na engrenagem ⚙️ → **Install Plugin from Disk...**
4. Selecione o arquivo `.zip` gerado
5. Reinicie o CLion

## Configuração

1. Vá em **Settings → Tools → 42 School Header**
2. Preencha seu **Login** e **Email** da 42
3. Marque/desmarque as opções de auto-insert e auto-update
4. Clique **Apply**

## Uso

### Automático
Basta criar um arquivo `.c` ou `.h` novo — o header é inserido automaticamente.

### Manual
Com um arquivo `.c` ou `.h` aberto:
- Menu **Tools → Insert 42 Header**
- Ou pressione **Alt+H**

Se o header já existir, apenas o timestamp `Updated:` é atualizado.

## Exemplo de header gerado

```c
/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/* main.c                                               :+:      :+:    :+:  */
/*                                                    +:+ +:+         +:+     */
/* By: gsilva <gsilva@student.42.fr>               +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+            */
/* Created: 2025/05/22 10:30:00 by gsilva           #+#    #+#                */
/* Updated: 2025/05/22 14:22:11 by gsilva          ###   ########.fr          */
/*                                                                            */
/* ************************************************************************** */
```

## Estrutura do projeto

```
42-header-plugin/
├── build.gradle.kts
├── settings.gradle.kts
└── src/main/
    ├── java/com/school42/header/
    │   ├── HeaderGenerator.java          # Gera o texto do header
    │   ├── actions/
    │   │   └── InsertHeaderAction.java   # Action Alt+H
    │   ├── listeners/
    │   │   ├── FileCreationListener.java # Auto-insert ao criar arquivo
    │   │   └── SaveListener.java         # Auto-update ao salvar
    │   └── settings/
    │       ├── HeaderSettings.java       # Persistência das configs
    │       ├── HeaderSettingsConfigurable.java
    │       └── HeaderSettingsPanel.java  # UI das configs
    └── resources/META-INF/
        └── plugin.xml
```
