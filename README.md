# Treinwijzer for Light Phone III

A free, open-source train planner for Dutch rail travel. Find your train, check your platform and follow your journey, with an interface built for LightOS.

<p>
  <img src="docs/screenshots/home.png" width="260" alt="Treinwijzer home screen with a live journey, departures and favourite stations">
  <img src="docs/screenshots/journey.png" width="260" alt="Journey timeline showing stops, a platform change and a transfer">
  <img src="docs/screenshots/disruption.png" width="260" alt="Disruption details explaining a strike affecting trains in Belgium">
</p>

Screenshots from the LightOS emulator.

## Features

- Live departures, platforms and train details.
- Journey planning with fares, stops and transfer information.
- Disruptions, delays and platform changes.
- Active journey tracking and alternative routes.
- Favourite stations, recent searches and nearby stations.
- Dutch and English interfaces.

Journey information updates while the tool is open. Unread journey alerts are retrieved when you reopen it; background notifications are not supported.

## Privacy

Favourites and preferences stay on your phone. Nearby stations are ranked locally, and your location is not sent to the online service.

Station searches and journey tracking use an online service hosted on Cloudflare, with rail data from NS. The tool explains this before its first connection. No ads, analytics or account signup.

## Development

Use JDK 17, Android SDK platform 36 and the included Gradle wrapper. Add your Android SDK path to an ignored `local.properties`:

```properties
sdk.dir=/path/to/Android/sdk
```

Build and check the tool:

```sh
./gradlew -DlightSdk.toolOnly=true -Ptreinwijzer.production=true :tool:testDebugUnitTest :tool:lintDebug :tool:assembleDebug
```

For the emulator, follow the [setup guide](docs/simulator.md), then run:

```sh
./scripts/install-tool.sh
```

Use `./scripts/install-tool.sh --minified` to test with code and resource shrinking. For a physical phone, follow [Light’s Tool Manager instructions](docs/sideloading/README.md).

Treinwijzer lives in [`tool/`](tool/). The SDK and build tools come from [lightphone/light-sdk](https://github.com/lightphone/light-sdk). See the [SDK documentation](docs/README.md) and [notification details](docs/notifications.md).

## Tool Library releases

Treinwijzer 1.0.3 (build 4) uses Light SDK 0.2.15. Its package ID is `nl.treinwijzer.lightphone`. Service badges display NS passenger line labels when supplied by the backend, with train-category labels as a fallback. Individual train numbers remain separate for journey tracking.

To submit a release, publish its Git commit or tag, then open [Light’s Dashboard](https://dashboard.thelightphone.com/) → Settings → Account → Developer Account → Manage Custom Tools → Treinwijzer → Submit build. Enter the public Git ref and changelog. Light builds and signs the tool from that source. Each submission needs a higher `versionCode` than the last Dashboard version; see [Light’s submission instructions](https://github.com/lightphone/light-sdk/blob/v0.2.15/README.md#submitting-your-tool).

## Contributing

Bug reports, translations and improvements are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md) for build checks and contribution guidelines.

## License

[MIT](LICENSE). Treinwijzer is an independent community project, not an official NS or Light Phone product.
