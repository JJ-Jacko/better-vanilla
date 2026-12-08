# Guidelines

## Documentation
### Official Development Documentation
`https://docs.fabricmc.net/develop/`

### API Documentation
* Minecraft Java Document: `build/docs/MC-doc`
* Fabric API Java Document: `https://maven.fabricmc.net/docs/fabric-api-0.167.0+26.3/`
* Fabric Loader Java Document: `https://maven.fabricmc.net/docs/fabric-loader-0.20.1/`

## Concrete implementation
* Source file: `.gradle/loom-cache/minecraftMaven/net/minecraft/minecraft-merged-*/*/minecraft-merged-*-*-sources.jar`

Use CLI tools to locate source file with a wildcard,
then read it with bounded, targeted extraction.
