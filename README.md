# Simple Voice Chat No Mic (UNOFFICIAL)

A dedicated-server Fabric 1.20.1 backport of [VoiceChatGroupMsg by lukasabbe](https://modrinth.com/mod/simple-voice-chat-group-msg). Based on the [MIT-licensed 1.21 branch](https://github.com/lukasabbe/VoiceChatGroupMsg/tree/c3116f0f6f67b30f8ad93e39796d50efdcdb7d4c). See LICENSE.

## Installation

Use Fabric Loader 0.16.14 or newer, Fabric API for 1.20.1 and Simple Voice Chat 1.20.1-2.6.22 or newer for that Minecraft version. Install this add-on on the dedicated server. Players use Simple Voice Chat to join groups. Enable groups on the server.

## Usage

Join a voice chat group and type /msgvc Meet at the village. The message goes to group members in the same dimension with a confirmation for the sender. This is a text command. Server logs and moderation tools may still record messages.

The backport handles missing connections during startup and checks sender and recipient membership again before delivery. It preserves the original dimension boundary.

## Build

Use JDK 21 with Gradle 8.14.3 and run gradle build. The release JAR in build/libs targets Java 17. The voice chat API is a compile-only dependency.

AI tools assisted with porting, testing, icon design and documentation.
