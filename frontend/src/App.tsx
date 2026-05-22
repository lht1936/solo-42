import { useState } from 'react';
import { certificateApi } from './api';
import { CertificateInfo } from './types';
import CertificateDisplay from './components/CertificateDisplay';
import MonitorList from './components/MonitorList';
import { Shield, Search, Loader2, Server, Monitor } from 'lucide-react';

function App() {
  const [domain, setDomain] = useState('');
  const [certInfo, setCertInfo] = useState<CertificateInfo | null>(null);
  const [loading, setLoading] = useState(false);
  const [activeTab, setActiveTab] = useState<'check' | 'monitor'>('check');
  const [monitorRefresh, setMonitorRefresh] = useState(0);

  const handleCheckCertificate = async () => {
    if (!domain.trim()) return;

    setLoading(true);
    setCertInfo(null);
    try {
      const data = await certificateApi.getCertificateInfo(domain);
      setCertInfo(data);
    } catch (error) {
      console.error('Failed to fetch certificate info:', error);
      setCertInfo({
        domain: domain,
        subject: '',
        issuer: '',
        validFrom: '',
        validTo: '',
        daysUntilExpiry: 0,
        signatureAlgorithm: '',
        publicKeyAlgorithm: '',
        publicKeySize: 0,
        sanList: [],
        serialNumber: '',
        version: '',
        chainValid: false,
        chain: [],
        error: '获取证书信息失败',
        success: false
      });
    }
    setLoading(false);
  };

  const handleKeyPress = (e: React.KeyboardEvent) => {
    if (e.key === 'Enter') {
      handleCheckCertificate();
    }
  };

  const handleAddToMonitor = async () => {
    if (!certInfo || !certInfo.success) return;
    setMonitorRefresh(prev => prev + 1);
    setActiveTab('monitor');
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-900 via-purple-900 to-slate-900">
      <div className="container mx-auto px-4 py-8">
        <div className="text-center mb-10">
          <div className="flex items-center justify-center gap-3 mb-4">
            <Shield className="text-purple-400" size={48} />
            <h1 className="text-4xl font-bold text-white">SSL 证书监控工具</h1>
          </div>
          <p className="text-gray-300 text-lg">
            快速查询SSL证书信息，批量监控多个域名，实时获取到期提醒
          </p>
        </div>

        <div className="flex justify-center mb-8">
          <div className="bg-white/10 backdrop-blur-lg rounded-lg p-1 flex gap-1">
            <button
              onClick={() => setActiveTab('check')}
              className={`px-6 py-2 rounded-md font-medium transition-all flex items-center gap-2 ${
                activeTab === 'check'
                  ? 'bg-purple-600 text-white'
                  : 'text-gray-300 hover:text-white hover:bg-white/10'
              }`}
            >
              <Search size={18} />
              证书查询
            </button>
            <button
              onClick={() => setActiveTab('monitor')}
              className={`px-6 py-2 rounded-md font-medium transition-all flex items-center gap-2 ${
                activeTab === 'monitor'
                  ? 'bg-purple-600 text-white'
                  : 'text-gray-300 hover:text-white hover:bg-white/10'
              }`}
            >
              <Monitor size={18} />
              批量监控
            </button>
          </div>
        </div>

        {activeTab === 'check' && (
          <div className="max-w-4xl mx-auto">
            <div className="bg-white/10 backdrop-blur-lg rounded-xl p-6 mb-8">
              <div className="flex gap-3">
                <div className="flex-1 relative">
                  <Server className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" size={20} />
                  <input
                    type="text"
                    value={domain}
                    onChange={(e) => setDomain(e.target.value)}
                    onKeyPress={handleKeyPress}
                    placeholder="输入域名，例如: example.com"
                    className="w-full pl-10 pr-4 py-3 bg-white/5 border border-white/20 rounded-lg text-white placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-purple-500 focus:border-transparent"
                  />
                </div>
                <button
                  onClick={handleCheckCertificate}
                  disabled={loading || !domain.trim()}
                  className="px-6 py-3 bg-purple-600 text-white rounded-lg font-medium hover:bg-purple-700 transition-colors disabled:opacity-50 disabled:cursor-not-allowed flex items-center gap-2"
                >
                  {loading ? (
                    <>
                      <Loader2 className="animate-spin" size={20} />
                      查询中...
                    </>
                  ) : (
                    <>
                      <Search size={20} />
                      查询
                    </>
                  )}
                </button>
              </div>
            </div>

            {certInfo && (
              <div className="space-y-6">
                <CertificateDisplay certInfo={certInfo} />
                {certInfo.success && (
                  <div className="text-center">
                    <button
                      onClick={handleAddToMonitor}
                      className="btn-primary"
                    >
                      添加到监控列表
                    </button>
                  </div>
                )}
              </div>
            )}
          </div>
        )}

        {activeTab === 'monitor' && (
          <div className="max-w-5xl mx-auto">
            <div className="bg-white/10 backdrop-blur-lg rounded-xl p-6">
              <MonitorList refreshTrigger={monitorRefresh} />
            </div>
          </div>
        )}

        <footer className="text-center mt-16 text-gray-400 text-sm">
          <p>SSL 证书监控工具 · 保护您的网站安全</p>
        </footer>
      </div>
    </div>
  );
}

export default App;
