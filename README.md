📌 Project Overview | 專案概述

This project focuses on Object-Oriented Programming (OOP) in Java, specifically implementing an extended console-based Werewolf Game. It demonstrates how to utilize classes, encapsulation, arrays, and complex conditional logic to manage multiple roles, camps, and game states within a text-based environment.

本專案聚焦於 Java 的物件導向程式設計（OOP），主要實作內容為開發一個擴充版的文字介面「狼人殺」遊戲。本實驗旨在展示如何透過類別、封裝機制、陣列以及複雜的條件判斷，在文字介面中管理多種角色、不同陣營與遊戲狀態。

🎯 Learning Objectives | 學習目標

Classes & Objects: Design a `Player` class as a blueprint to instantiate individual player objects.

Encapsulation: Use `private` fields and expose safe access via `public` getter/setter methods.

Control Flow: Apply nested loops (`while`, `for`) and conditional statements (`if`, `nested if`) to manage the Day/Night cycle and voting system.

System Logic: Implement win-condition detection for different camps (Good / Bad / Neutral).

類別與物件：設計 `Player` 類別作為藍圖，將每位玩家實體化為獨立物件。

封裝機制：使用 `private` 隱藏內部狀態，並透過 `public` getter/setter 方法提供安全的存取管道。

流程控制：應用迴圈（`while`, `for`）與條件判斷（`if`, `nested if`）來管理日夜交替與投票系統。

系統邏輯：實作不同陣營（好人 / 壞人 / 中立）的勝利條件偵測機制。

🐺 System Architecture & Game Logic | 系統架構與遊戲邏輯

1. Roles & Camps (角色與陣營)

The game supports configurable player counts for the following roles:
* Werewolf (Bad): Kills one player during the night.
* Seer (Good): Checks the camp of one player during the night.
* Villager (Good): No special abilities, participates in daytime voting.
* Fool (Neutral): Wins the game independently if exiled by daytime voting.

2. Win Conditions (勝利條件)

* Good Camp Wins: All Werewolves are eliminated.
* Bad Camp Wins: The number of alive Werewolves is greater than or equal to the number of alive Good players.
* Neutral Camp Wins: The Fool is exiled during the day phase.

💻 Implementation Details | 實作細節

Language: Java 11+

Classes:
* `JAVA_0310_Assignments_1`: The main class handling the game loop, user input (`java.util.Scanner`), and system events.
* `Player`: An inner class representing user data, strictly enforcing encapsulation for properties like `id`, `roleName`, `camp`, and `isAlive`.

🚀 Usage | 執行方式

Clone the repository:
```bash
git clone [https://github.com/tch107146/JAVA-0310-Assignments-1.git](https://github.com/tch107146/JAVA-0310-Assignments-1.git)