# hibersap.org

The source of the [Hibersap](https://hibersap.org) website, generated with [Quarkus Roq](https://iamroq.dev).

## Prerequisites

- Java 21 or newer
- Maven is not needed: use the Maven wrapper `./mvnw` included in the repository.

## Working on the site

Start the development server with live reload:

```bash
./mvnw quarkus:dev
```

Then open <http://localhost:8080>. Changes to content, templates and styles show up after a browser reload.

Generate the static site into `target/roq`:

```bash
QUARKUS_ROQ_GENERATOR_BATCH=true ./mvnw package quarkus:run
```

## Structure

| Path | Content |
|---|---|
| `content/` | Pages (AsciiDoc or HTML). `content/details/index.html` is published as `/details/`. |
| `content/news/` | News posts, named `YYYY-MM-DD-name.adoc`; published as `/news/YYYY/MM/DD/name/`. |
| `content/documentation/reference/` | The reference manual: `index.adoc` includes the chapters `_*.adoc`. Files starting with `_` are not published on their own. |
| `templates/layouts/` | Page frames ([Qute](https://quarkus.io/guides/qute-reference) templates): `default` for all pages, `post` for news, `reference` for the manual. |
| `templates/partials/` | Header, footer and post metadata, included by the layouts. |
| `public/` | Files published as they are: images, CSS, `robots.txt`, `CNAME`. |
| `src/main/resources/application.properties` | Site configuration (URL, news collection, AsciiDoc attributes). |
| `src/main/java/` | Small template extensions (news teaser, date format), with unit tests in `src/test/java/`. |

### Writing a news post

Create `content/news/YYYY-MM-DD-name.adoc`:

```asciidoc
= Hibersap 1.5.0 released
Your Name

Teaser text shown on the news overview.

++++
<!--more-->
++++

The rest of the post, shown only on the post's own page.
```

## Publishing

Every push to `develop` builds the site and publishes it to GitHub Pages
(see `.github/workflows/publish.yml`). Pull requests are built and tested, but not published.

In the repository settings, *Pages → Build and deployment → Source* must be set to *GitHub Actions*.

## Security

The published site is static HTML and CSS without JavaScript; Java and its libraries run only at build time.

- Dependabot proposes updates for Maven dependencies and GitHub Actions (`.github/dependabot.yml`).
- Scan all dependencies for known vulnerabilities (fails for CVSS 7 or higher; free NVD API key from
  <https://nvd.nist.gov/developers/request-an-api-key>):

  ```bash
  NVD_API_KEY=... ./mvnw -Psecurity verify
  ```

  The report is written to `target/dependency-check-report.html`.
