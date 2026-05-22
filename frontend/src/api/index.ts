import axios from 'axios';
import { CertificateInfo, MonitoredDomain } from '../types';

const API_BASE_URL = '/api';

export const certificateApi = {
  getCertificateInfo: async (domain: string): Promise<CertificateInfo> => {
    const response = await axios.get(`${API_BASE_URL}/certificate`, {
      params: { domain }
    });
    return response.data;
  }
};

export const monitorApi = {
  getAllMonitoredDomains: async (): Promise<MonitoredDomain[]> => {
    const response = await axios.get(`${API_BASE_URL}/monitor`);
    return response.data;
  },

  addMonitoredDomain: async (domain: string, email: string, alertEnabled: boolean, daysBeforeAlert?: number): Promise<MonitoredDomain> => {
    const response = await axios.post(`${API_BASE_URL}/monitor`, {
      domain,
      email,
      alertEnabled,
      daysBeforeAlert
    });
    return response.data;
  },

  deleteMonitoredDomain: async (id: number): Promise<void> => {
    await axios.delete(`${API_BASE_URL}/monitor/${id}`);
  },

  checkDomainCertificate: async (id: number): Promise<CertificateInfo> => {
    const response = await axios.post(`${API_BASE_URL}/monitor/${id}/check`);
    return response.data;
  }
};
