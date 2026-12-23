# Circle of Craft

> **Agent Instructions Sync:** This file is paired with [`CLAUDE.md`](CLAUDE.md) and [`GEMINI.md`](GEMINI.md). Always read and follow both `CLAUDE.md` (architecture, build/test, and code conventions) and `AGENTS.md` (workflow, in-game demos, and multi-version PR policy), and keep all three files referencing each other.

## In-game demos

For every feature, capture in-game screenshots or a short video showing the feature working in Minecraft. Include the demo in the pull request or final handoff. Use video when motion, timing, or sound is needed to show the feature.

## Pull requests across Minecraft versions

When preparing a change to hand off as a pull request, port it to both supported Minecraft branches, `mc/1.20.1` and `mc/1.21.1`. The `mc/26.1` branch is out of scope until the user asks to resume ports for it.

Open a separate pull request against each version branch and preserve any original contributor credit on each port. Link the version-specific pull requests together and report them together. If a version is blocked, identify the branch and the concrete blocker in the handoff. Follow a narrower version scope when the user explicitly requests one.

## Pull request #110 integration

Track every change from #110 until it is integrated or the user approves dropping it. Ask the user before dropping any item. Keep blocked items on the tracker with their source and the decision they need.
