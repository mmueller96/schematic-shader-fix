# Changelog

Each section is used as the release notes of that version on GitHub and Modrinth.

## 1.2.1

- Support Iris 1.12 for Minecraft 26.3, built against Litematica 0.29.2, MaLiLib 0.30.3 and
  Iris 1.12.3.
- Iris 1.12 no longer has the pipeline cache that leaked, so the memory leak fix from 1.2.0 is
  only needed with Iris 1.11.

Requires Litematica 0.29.1+, MaLiLib 0.30.2+ and Iris 1.11.6+.

## 1.2.0

- Fix a memory leak on every dimension change and shader reload while an Iris shader pack is
  active. Iris caches the pipelines of its shader programs and never clears that cache, so each
  destroyed Iris pipeline stayed in memory. The cache is now cleared after Iris destroys a pipeline.

Requires Litematica 0.29.1+, MaLiLib 0.30.2+ and Iris 1.11.6+.

## 1.1.0

- Fix water, stained glass and other translucent schematic blocks being invisible while an Iris
  shader pack is active. Litematica's translucent pipelines now use the Iris terrain translucent
  shader instead of the Sodium one, which expects a different vertex format.

Requires Litematica 0.29.1+, MaLiLib 0.30.2+ and Iris 1.11.6+.

## 1.0.0

First release for Minecraft 26.3.

- Fix schematic blocks stretching into huge "exploding" walls while an Iris shader pack is active.
  Schematic meshes are now always built in the vertex format Iris expects and get rebuilt when
  shaders are toggled.
- Fix diagonal "X" lines on the MaLiLib schematic overlay outlines while a shader pack is active.

Requires Litematica 0.29.1+, MaLiLib 0.30.2+ and Iris 1.11.6+.
