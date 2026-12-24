<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Word Reversal Tools: Shows first and last letters and reverses an input word.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Shows first and last letters and reverses an input word. It asks its questions in small pop-up windows and prints the answer to the console.

This is a revision exercise.

## See it in action

### Isolatechar

<p align="center">
  <img src="docs/images/demo-1.webp" width="622" alt="Animated walkthrough: one window and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/run1-step-01.png" width="360" alt="Input window asking &quot;Enter a word.&quot; with &quot;planet&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Enter a word.” Sample answer: <code>planet</code></td>
  </tr>
</table>

What it prints:

```text
The first letter is p
the last letter is t
the reversed word is tenalp
```

### Reverse

<p align="center">
  <img src="docs/images/demo-2.webp" width="622" alt="Animated walkthrough: one window and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/run2-step-01.png" width="360" alt="Input window asking &quot;Type in any word and enter&quot; with &quot;window&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Type in any word and enter” Sample answer: <code>window</code></td>
  </tr>
</table>

What it prints:

```text
wodniw
```

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Main features

- Shows first and last letters and reverses an input word.
- Reverses an entered word character by character.

## Build and run

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant compile
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" reverse.Reverse
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `reverse.Reverse`
- `isolatechar.Isolatechar`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Known limitations

- Empty input fails.
- No cancellation handling.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE Swing/AWT. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`components/` retains related source projects and their original build files; the root Ant build compiles their shared sources together. APIs and alternative entrypoints are retained without merging their algorithms.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. Related components and API variants are retained in this repository rather than split into duplicate repositories. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
