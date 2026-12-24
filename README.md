<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Car Dealership Simulator: Dialog-based vehicle and upgrade selection with printed mock receipts.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Dialog-based vehicle and upgrade selection with printed mock receipts. It asks its questions in small pop-up windows and gives its answers in pop-up windows and in the console.

This is a full application.

## See it in action

<p align="center">
  <img src="docs/images/demo.webp" width="640" alt="Animated walkthrough: 21 windows and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-06.png" width="360" alt="Input window asking &quot;Please enter your name user&quot; with &quot;Alex&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-09.png" width="360" alt="Input window asking &quot;1=cars 2=parts&quot; with &quot;1&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 6.</b> It asks “Please enter your name user” Sample answer: <code>Alex</code></td>
    <td align="center"><b>Step 9.</b> It asks “1=cars 2=parts” Sample answer: <code>1</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-11.png" width="360" alt="Input window asking &quot;1=Bmw 2=Nissan&quot; with &quot;1&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-18.png" width="360" alt="Message window: &quot;Congratulations on purchasing your brand new car Alex hope you enjoy it.&quot;"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 11.</b> It asks “1=Bmw 2=Nissan” Sample answer: <code>1</code></td>
    <td align="center"><b>Step 18.</b> It answers: “Congratulations on purchasing your brand new car Alex hope you enjoy it.”</td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/step-19.png" width="360" alt="Message window: &quot;Please rate your experience with us as we would love to recieve your feed back&quot;"></td>
    <td align="center" width="50%"><img src="docs/screenshots/step-21.png" width="360" alt="Message window: &quot;Alex before you go we would like to thank you for choosing us as your dealership. We hope to see you soon good bye Alex.&quot;"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 19.</b> It answers: “Please rate your experience with us as we would love to recieve your feed back”</td>
    <td align="center"><b>Step 21.</b> It answers: “Alex before you go we would like to thank you for choosing us as your dealership. We hope to see you soon good bye Alex.”</td>
  </tr>
</table>

What it prints:

```text
******************************************
Reciept
Generic car dealership
26 safe avenue,1526
R 1 200 000
Thank you for your purchase Alex
Enjoy your day
******************************************
```

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Build and run

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" carContributor.CarContributor
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `carContributor.CarContributor`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Known limitations

- No database, actual purchasing, payments or invoice delivery despite UI claims; fixed catalog.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE / Swing. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: ['1.8'].

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
