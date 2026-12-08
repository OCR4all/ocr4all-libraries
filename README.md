# OCR4all libraries archive

This repository preserves the discontinued OCR4all rewrite. Each folder contains the corresponding repository’s default-branch snapshot. Each original branch retains its commit IDs and authors.

| Repository | Default branch | Original history |
| --- | --- | --- |
| [ocr4all-app-calamari-communication](./ocr4all-app-calamari-communication/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/fe5b82b62f60bd344c1d01a045611154d74eab1a) |
| [ocr4all-app-calamari-msa](./ocr4all-app-calamari-msa/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/94f005e4d030157335c2e700c5a7f1ff86d9ee59) |
| [ocr4all-app-calamari-spi](./ocr4all-app-calamari-spi/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/88ba9d9d776b34a226ea38f8dde7c2eaf2e19088) |
| [ocr4all-app-communication](./ocr4all-app-communication/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/5910766076f89865359f8ed609a0ce78d72db366) |
| [ocr4all-app-msa](./ocr4all-app-msa/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/2640cfc489dc5cd109402a560a4434c9f36794fa) |
| [ocr4all-app-ocrd-communication](./ocr4all-app-ocrd-communication/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/8ace5cd394fc9ffeacc276a9a96f6e27797e1003) |
| [ocr4all-app-ocrd-msa](./ocr4all-app-ocrd-msa/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/8ec98196e8ae76586b86364d340cf9406960dd3a) |
| [ocr4all-app-ocrd-spi](./ocr4all-app-ocrd-spi/) | `develop` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/d0a7044e2f6ca28016566c2fc448239c471df03a) |
| [ocr4all-app-persistence](./ocr4all-app-persistence/) | `develop` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/fd98f7d9575ea9a5b8c4d494fc803247d3d475d8) |
| [ocr4all-app-spi](./ocr4all-app-spi/) | `develop` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/2ba7f0c5ddab8f026ec0cc4bc2a4dd4b702084c5) |
| [ocr4all-app](./ocr4all-app/) | `develop` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/1cb46177eba9cca23db33d72ce2ffafe74e1cf64) |
| [ocr4all-backend](./ocr4all-backend/) | `develop` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/c53cb4becf52d086287e205b30963937ff6111cf) |
| [ocr4all-libraries-docker](./ocr4all-libraries-docker/) | `main` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/8c5e8cd4b5df965a2b655e3d4a8bbd9eb4c6d853) |
| [ocr4all-libraries-frontend](./ocr4all-libraries-frontend/) | `develop` | [Browse history](https://github.com/OCR4all/ocr4all-libraries/commits/781a4a480a6d85a108bac88f3d7aea3b2e542ce1) |

## Recovering history

After cloning this archive, use `git switch -c recovered origin/archive/<repository>/<branch>` to check out an original branch at its original root.

The backend contains historical submodule pointers. Their pinned commits are available in this repository. Use `git show <pinned-commit>:<path>` to read a file at the pinned revision.
