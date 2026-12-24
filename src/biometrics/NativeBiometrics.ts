import { TurboModuleRegistry, type TurboModule } from 'react-native';

export interface Spec extends TurboModule {
  isBiometricAvailable(): boolean;
  authenticate(title: string, subtitle: string): Promise<boolean>;
}

export default TurboModuleRegistry.getEnforcing<Spec>('Biometrics');
