# GENYO Discord Bot
A bot for the [GENYO Discord server](https://genyo.dev/discord), written in Java using the [Discord JDA](https://github.com/discord-jda/JDA) and **Spring Boot**.<br />

## Purpose
Automatically sends a message whenever there's a new Genyo version available. <br />
This is achieved via *webhooks* sent from GitHub, triggered when there's a new release posted. <br />
The webhooks are received and processed using **Spring Boot**.

## Currently private
As for now, the bot can only be used in the main Genyo Discord server, but I'll make it public whenever I make time to develop it further.

## Commands
| Command   | Description                                                     |
|-----------|-----------------------------------------------------------------|
| `/help`   | Displays every info you need to know about the bot.             |
| `/status` | Displays every *important* info you need to know about the bot. |
| `/toggle` | Toggles the bot on/off                                          |

## Preview
<img src="assets/botpreview.png" alt="preview">

## Why
Bored

### License
[Still yolo](https://github.com/GenyoDevelopment/genyo-bot/blob/jda/LICENSE)