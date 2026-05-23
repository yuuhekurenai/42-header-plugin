<div align="center">

# 42 School Header — CLion Plugin

**Automatically inserts and maintains the 42 School header in `.c` and `.h` files.**

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JetBrains](https://img.shields.io/badge/JetBrains-CLion-000000?style=for-the-badge&logo=jetbrains&logoColor=white)
![Build](https://img.shields.io/badge/build-passing-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/license-MIT-blue?style=for-the-badge)

</div>

---

## Preview

```c
/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   ft_strncpy.c                                       :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: gsilva <gsilva@student.42porto.com>        +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/05/22 10:30:00 by gsilva            #+#    #+#             */
/*   Updated: 2025/05/22 14:55:21 by gsilva           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */
```

---

## Features

- **Auto-insert** — header is injected automatically when a new `.c` or `.h` file is created
- **Auto-update** — the `Updated:` timestamp refreshes on every save, no manual work needed
- **Manual trigger** — insert or update via `Tools → Insert 42 Header` or the `Alt+H` shortcut
- **Configurable** — set your login and email once in `Settings → Tools → 42 School Header`
- **Always 80 chars** — each header line is pixel-perfect at exactly 80 characters, matching the Norminette standard

---

## Installation

### Requirements

- JDK 17+
- CLion 2024.1+ (build 241+)

### Build from source

```bash
git clone https://github.com/your-username/42-header-plugin.git
cd 42-header-plugin
.\gradlew.bat buildPlugin        # Windows
./gradlew buildPlugin            # Linux / macOS
```

The installable plugin will be at:
```
build/distributions/42-header-plugin-1.0.0.zip
```

### Install in CLion

1. Open CLion
2. Go to **Settings → Plugins**
3. Click the gear icon **⚙** → **Install Plugin from Disk...**
4. Select the `.zip` file generated above
5. Restart CLion

---

## Configuration

Navigate to **Settings → Tools → 42 School Header** and fill in your credentials:

| Field | Example |
|---|---|
| Login | `gsilva` |
| Email | `gsilva@student.42porto.com` |
| Auto-insert on file creation | ✅ enabled by default |
| Auto-update timestamp on save | ✅ enabled by default |

---

## Usage

| Action | How |
|---|---|
| New `.c` / `.h` file | Header inserted automatically |
| Save file | `Updated:` timestamp refreshed automatically |
| Insert manually | `Alt+H` or `Tools → Insert 42 Header` |
| Update existing header | Same shortcut — detects and updates only the timestamp |

---

## Project Structure

```
42-header-plugin/
├── build.gradle.kts
├── settings.gradle.kts
└── src/main/
    ├── java/com/school42/header/
    │   ├── HeaderGenerator.java                  # Builds the header string (80-char precision)
    │   ├── actions/
    │   │   └── InsertHeaderAction.java           # Alt+H action handler
    │   ├── listeners/
    │   │   ├── FileCreationListener.java         # Triggers on new file creation
    │   │   └── SaveListener.java                 # Updates timestamp on save
    │   └── settings/
    │       ├── HeaderSettings.java               # Persistent state (login, email, flags)
    │       ├── HeaderSettingsConfigurable.java   # Settings page registration
    │       └── HeaderSettingsPanel.java          # Settings UI panel
    └── resources/META-INF/
        └── plugin.xml                            # Plugin descriptor
```

---

## How It Works

The core challenge is generating a header where every line is **exactly 80 characters**, regardless of the filename length, login, or email.

Each line is composed of a dynamic left part and a fixed right-side suffix. The padding between them is calculated as:

```
spaces = 80 - len(left) - len(right)
```

The suffixes (`:+:      :+:    :+:   */`, `+#+  +:+       +#+        */`, etc.) were extracted from real 42 School headers and hardcoded to guarantee pixel-perfect output every time.

The `SaveListener` uses a regex to match the `Updated:` line and rebuilds it with a fresh timestamp on each save, without touching the rest of the file.

---

## Built With

- [IntelliJ Platform SDK](https://plugins.jetbrains.com/docs/intellij/welcome.html) — plugin framework
- [Gradle IntelliJ Plugin](https://github.com/JetBrains/gradle-intellij-plugin) — build tooling
- Java 17

---

<div align="center">
  Made for the 42 School community
</div>
