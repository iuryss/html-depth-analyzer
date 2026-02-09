# HTML Depth Analyzer

Command-line Java application that retrieves an HTML document from a given URL and outputs the text located at the deepest level of the HTML structure.

If multiple text nodes exist at the maximum depth, the first one found is returned.

The solution is intentionally implemented without external libraries or native HTML/XML parsers, using only core JDK features.

---

## Problem Overview

Given an HTML document where:

- Each line contains either:
    - an opening tag
    - a closing tag
    - or a text node
- Tags always appear in pairs
- No attributes are present in tags
- Lines may contain indentation or be empty

The program identifies the text node with the greatest nesting depth.

If the HTML structure is invalid, the program reports it accordingly.

---

## Expected Output

The program prints **exactly one** of the following to standard output:

- The deepest text found in the HTML
- `malformed HTML` — if the document structure is invalid
- `URL connection error` — if the HTML cannot be retrieved

---

## Requirements

- Java Development Kit **17**
- No external libraries
- No usage of native HTML/XML/DOM APIs

---

## Compile

From the directory containing the source files:

```bash
javac HtmlAnalyzer.java
```

## Run
```bash
java HtmlAnalyzer <url>
```
Example:

```bash
java HtmlAnalyzer http://example.com/sample.html
```