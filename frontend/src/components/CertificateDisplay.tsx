import { CertificateInfo } from '../types';
import { Shield, ShieldAlert, ShieldCheck, Calendar, Key, Globe, Lock, AlertTriangle, CheckCircle, XCircle } from 'lucide-react';

interface CertificateDisplayProps {
  certInfo: CertificateInfo;
}

const CertificateDisplay: React.FC<CertificateDisplayProps> = ({ certInfo }) => {
  if (!certInfo.success) {
    return (
      <div className="card bg-red-50 border border-red-200">
        <div className="flex items-center gap-3 text-red-600">
          <AlertTriangle size={24} />
          <div>
            <h3 className="font-semibold text-lg">获取证书失败</h3>
            <p className="text-sm">{certInfo.error || '未知错误'}</p>
          </div>
        </div>
      </div>
    );
  }

  const getExpiryStatus = () => {
    if (certInfo.daysUntilExpiry <= 0) return { color: 'text-red-600', bg: 'bg-red-50', status: '已过期' };
    if (certInfo.daysUntilExpiry <= 7) return { color: 'text-red-600', bg: 'bg-red-50', status: '即将过期' };
    if (certInfo.daysUntilExpiry <= 30) return { color: 'text-yellow-600', bg: 'bg-yellow-50', status: '临近过期' };
    return { color: 'text-green-600', bg: 'bg-green-50', status: '正常' };
  };

  const expiryStatus = getExpiryStatus();
  const formatDate = (dateStr: string) => new Date(dateStr).toLocaleString('zh-CN');
  const extractCN = (dn: string) => {
    const match = dn.match(/CN=([^,]+)/);
    return match ? match[1] : dn;
  };

  return (
    <div className="space-y-6">
      <div className={`card ${expiryStatus.bg} border`}>
        <div className="flex items-center justify-between">
          <div className="flex items-center gap-3">
            {certInfo.daysUntilExpiry <= 0 ? (
              <XCircle className="text-red-500" size={32} />
            ) : certInfo.daysUntilExpiry <= 30 ? (
              <AlertTriangle className={expiryStatus.color} size={32} />
            ) : (
              <ShieldCheck className="text-green-500" size={32} />
            )}
            <div>
              <h2 className="text-xl font-bold">{certInfo.domain}</h2>
              <p className={`${expiryStatus.color} font-medium`}>
                {expiryStatus.status} · 剩余 {certInfo.daysUntilExpiry} 天
              </p>
            </div>
          </div>
          <div className={`px-3 py-1 rounded-full text-sm font-medium ${certInfo.chainValid ? 'bg-green-100 text-green-700' : 'bg-red-100 text-red-700'}`}>
            {certInfo.chainValid ? '证书链完整' : '证书链不完整'}
          </div>
        </div>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="card">
          <div className="flex items-center gap-2 mb-4">
            <Calendar size={20} className="text-blue-500" />
            <h3 className="font-semibold">有效期</h3>
          </div>
          <div className="space-y-3">
            <div>
              <p className="text-sm text-gray-500">签发时间</p>
              <p className="font-medium">{formatDate(certInfo.validFrom)}</p>
            </div>
            <div>
              <p className="text-sm text-gray-500">过期时间</p>
              <p className="font-medium">{formatDate(certInfo.validTo)}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center gap-2 mb-4">
            <Lock size={20} className="text-blue-500" />
            <h3 className="font-semibold">签发信息</h3>
          </div>
          <div className="space-y-3">
            <div>
              <p className="text-sm text-gray-500">主题 (CN)</p>
              <p className="font-medium truncate" title={certInfo.subject}>{extractCN(certInfo.subject)}</p>
            </div>
            <div>
              <p className="text-sm text-gray-500">签发机构</p>
              <p className="font-medium truncate" title={certInfo.issuer}>{extractCN(certInfo.issuer)}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center gap-2 mb-4">
            <Key size={20} className="text-blue-500" />
            <h3 className="font-semibold">加密算法</h3>
          </div>
          <div className="space-y-3">
            <div>
              <p className="text-sm text-gray-500">签名算法</p>
              <p className="font-medium">{certInfo.signatureAlgorithm}</p>
            </div>
            <div>
              <p className="text-sm text-gray-500">公钥算法</p>
              <p className="font-medium">{certInfo.publicKeyAlgorithm} {certInfo.publicKeySize} bits</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center gap-2 mb-4">
            <Shield size={20} className="text-blue-500" />
            <h3 className="font-semibold">证书信息</h3>
          </div>
          <div className="space-y-3">
            <div>
              <p className="text-sm text-gray-500">版本</p>
              <p className="font-medium">{certInfo.version}</p>
            </div>
            <div>
              <p className="text-sm text-gray-500">序列号</p>
              <p className="font-medium font-mono text-sm">{certInfo.serialNumber}</p>
            </div>
          </div>
        </div>
      </div>

      <div className="card">
        <div className="flex items-center gap-2 mb-4">
          <Globe size={20} className="text-blue-500" />
          <h3 className="font-semibold">SAN 域名列表 ({certInfo.sanList?.length || 0})</h3>
        </div>
        {certInfo.sanList && certInfo.sanList.length > 0 ? (
          <div className="flex flex-wrap gap-2">
            {certInfo.sanList.map((san, index) => (
              <span key={index} className="px-2 py-1 bg-gray-100 rounded text-sm font-mono">
                {san}
              </span>
            ))}
          </div>
        ) : (
          <p className="text-gray-500">无 SAN 域名</p>
        )}
      </div>

      {certInfo.chain && certInfo.chain.length > 0 && (
        <div className="card">
          <div className="flex items-center gap-2 mb-4">
            {certInfo.chainValid ? (
              <CheckCircle size={20} className="text-green-500" />
            ) : (
              <ShieldAlert size={20} className="text-red-500" />
            )}
            <h3 className="font-semibold">证书链 ({certInfo.chain.length})</h3>
          </div>
          <div className="space-y-3">
            {certInfo.chain.map((chainCert, index) => (
              <div key={index} className="p-3 bg-gray-50 rounded-lg border">
                <div className="flex items-center justify-between mb-2">
                  <span className="text-sm font-medium">
                    {index === 0 ? '服务器证书' : chainCert.isRoot ? '根证书' : `中间证书 ${index}`}
                  </span>
                  {chainCert.isRoot && (
                    <span className="px-2 py-0.5 bg-blue-100 text-blue-700 text-xs rounded">根证书</span>
                  )}
                </div>
                <div className="text-sm space-y-1">
                  <p><span className="text-gray-500">主题:</span> {extractCN(chainCert.subject)}</p>
                  <p><span className="text-gray-500">签发者:</span> {extractCN(chainCert.issuer)}</p>
                  <p><span className="text-gray-500">有效期至:</span> {formatDate(chainCert.validTo)}</p>
                </div>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  );
};

export default CertificateDisplay;
