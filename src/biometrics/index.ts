import NativeBiometrics from './NativeBiometrics';

const log = (message: string, ...args: unknown[]) => {
  if (__DEV__) {
    console.log(`[TurboVault.Biometrics] ${message}`, ...args);
  }
};

export function isBiometricAvailable(): boolean {
  const available = NativeBiometrics.isBiometricAvailable();
  log('isBiometricAvailable ->', available);
  return available;
}

export async function authenticate(
  title: string,
  subtitle: string
): Promise<boolean> {
  log('authenticate: requesting prompt');
  try {
    const result = await NativeBiometrics.authenticate(title, subtitle);
    log('authenticate: resolved ->', result);
    return result;
  } catch (e) {
    log('authenticate: rejected', (e as { code?: string }).code);
    throw e;
  }
}
