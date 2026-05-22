export interface CertificateInfo {
  domain: string;
  subject: string;
  issuer: string;
  validFrom: string;
  validTo: string;
  daysUntilExpiry: number;
  signatureAlgorithm: string;
  publicKeyAlgorithm: string;
  publicKeySize: number;
  sanList: string[];
  serialNumber: string;
  version: string;
  chainValid: boolean;
  chain: ChainCertificate[];
  error: string;
  success: boolean;
}

export interface ChainCertificate {
  subject: string;
  issuer: string;
  validFrom: string;
  validTo: string;
  signatureAlgorithm: string;
  isRoot: boolean;
}

export interface MonitoredDomain {
  id: number;
  domain: string;
  email: string;
  alertEnabled: boolean;
  daysBeforeAlert: number;
  lastChecked: string;
  createdAt: string;
  updatedAt: string;
}
