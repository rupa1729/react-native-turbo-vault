# react-native-turbo-vault

encrypted storage and biometrics modules 

## Installation


```sh
npm install react-native-turbo-vault
```


## Usage


```js
import { isBiometricAvailable, authenticate } from 'react-native-turbo-vault';

if (isBiometricAvailable()) {
  await authenticate('Unlock', 'Confirm your identity');
}
```

## Adding a new module

Each feature lives in its own folder under `src/` (e.g. `src/biometrics`):

1. Create `src/<feature>/Native<Name>.ts` with the TurboModule spec (codegen picks up every `Native*.ts` under `src`).
2. Export the JS API from `src/<feature>/index.ts` and re-export it from `src/index.tsx`.
3. Implement the native class under `android/src/main/java/com/turbovault/` extending the generated `Native<Name>Spec`, and register it in `TurboVaultPackage`.


## Contributing

- [Development workflow](CONTRIBUTING.md#development-workflow)
- [Sending a pull request](CONTRIBUTING.md#sending-a-pull-request)
- [Code of conduct](CODE_OF_CONDUCT.md)

## License

MIT

---

Made with [create-react-native-library](https://github.com/callstack/react-native-builder-bob)
