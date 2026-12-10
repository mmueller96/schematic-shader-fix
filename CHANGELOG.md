# Changelog

Each section is used as the release notes of that version on GitHub and Modrinth.

## 1.3.0

First release for Minecraft 26.4.

- Update to Litematica 0.30.0, MaLiLib 0.31.0 and Iris 1.12.4 for Minecraft 26.4.
- The memory leak fix from 1.2.0 was removed: Iris for Minecraft 26.4 no longer has the pipeline
  cache that leaked, so the leak is fixed in Iris itself.

Requires Litematica 0.30.0+, MaLiLib 0.31.0+ and Iris 1.12.4+.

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
