# <img src="images/codexp.png" alt="CodeXP" width="32" height="32"/> CodeXP

![Build](https://github.com/ByteAurora/intellij-codexp/actions/workflows/ci.yml/badge.svg)
[![Version](https://img.shields.io/jetbrains/plugin/v/21896-codexp.svg)](https://plugins.jetbrains.com/plugin/21896-codexp)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/21896-codexp.svg)](https://plugins.jetbrains.com/plugin/21896-codexp)

<!-- Plugin description -->
Turn everyday coding into XP, challenges, and levels in your JetBrains IDE.

- Earn XP from typing, editing, saving, building, running, debugging, and other IDE actions.
- Track your progress, active challenges, completed challenges, and activity in one dashboard.
- Collect and equip 30 animated crests and 24 titles. Keep your crest and level visible with a draggable mini crest.
- See newly unlocked crests and titles in celebrations and open them from the dashboard or notification.
- Reach level 150, then keep earning choice credits to unlock more collection items.
- Choose Subtle or Celebratory effects, enable Reduce motion, or use standard IntelliJ notifications.

Progress is stored locally in your IDE profile. Upgrades preserve earned XP, challenge history, and preferences.
<!-- Plugin description end -->

## Install

Search for **CodeXP** in **Settings/Preferences > Plugins > Marketplace**, install it, and restart when prompted.

Supports IntelliJ Platform **2023.3 through 2026.3**. For offline installation, download the ZIP from the [latest release](https://github.com/ByteAurora/intellij-codexp/releases/latest) and choose **Install Plugin from Disk**.

## New in 2.4.0

Level up or complete a challenge to see what you unlocked. In an IntelliJ notification, **View in collection** opens that reward. On the dashboard, **New** opens the first item you haven't viewed yet. Nothing is equipped automatically.

<p>
  <img src="images/2.4.0/dashboard-dark.png" alt="Dashboard with the new collection count beside the collection button" width="360" />
  <img src="images/2.4.0/gallery-dark.png" alt="Crest collection with the Mark all as seen button" width="360" />
</p>

**Mark all as seen** clears the current New marks across both crests and titles, even when a filter is active. It never spends a credit or changes your progress.

<img src="images/2.4.0/level-unlock.gif" alt="Level 10 celebration revealing the Wings crest" width="520" />

Previews use the 2.4.0 UI and effect renderer with a demo profile.

## More

- [User guide](docs/user-guide.md): dashboard, collection, mini crest, preferences, and updating an existing profile.
- [Release notes](https://github.com/ByteAurora/intellij-codexp/releases) and the [CodeXP blog](https://byteaurora.github.io/categories/codexp/).
- [Report an issue](https://github.com/ByteAurora/intellij-codexp/issues) or [contribute](CONTRIBUTING.md).

Based on the [IntelliJ Platform Plugin Template](https://github.com/JetBrains/intellij-platform-plugin-template).
