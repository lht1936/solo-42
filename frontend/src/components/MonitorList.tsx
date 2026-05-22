import { useState, useEffect } from 'react';
import { MonitoredDomain, CertificateInfo } from '../types';
import { monitorApi, certificateApi } from '../api';
import { Trash2, RefreshCw, Plus, Eye, Bell, BellOff, Clock } from 'lucide-react';
import CertificateDisplay from './CertificateDisplay';

interface MonitorListProps {
  refreshTrigger: number;
}

const MonitorList: React.FC<MonitorListProps> = ({ refreshTrigger }) => {
  const [domains, setDomains] = useState<MonitoredDomain[]>([]);
  const [loading, setLoading] = useState(false);
  const [showAddModal, setShowAddModal] = useState(false);
  const [selectedCert, setSelectedCert] = useState<CertificateInfo | null>(null);
  const [newDomain, setNewDomain] = useState('');
  const [newEmail, setNewEmail] = useState('');
  const [daysBeforeAlert, setDaysBeforeAlert] = useState(30);

  useEffect(() => {
    fetchDomains();
  }, [refreshTrigger]);

  const fetchDomains = async () => {
    setLoading(true);
    try {
      const data = await monitorApi.getAllMonitoredDomains();
      setDomains(data);
    } catch (error) {
      console.error('Failed to fetch domains:', error);
    }
    setLoading(false);
  };

  const handleAddDomain = async () => {
    if (!newDomain.trim()) return;
    try {
      await monitorApi.addMonitoredDomain(newDomain, newEmail, true, daysBeforeAlert);
      setNewDomain('');
      setNewEmail('');
      setShowAddModal(false);
      fetchDomains();
    } catch (error) {
      console.error('Failed to add domain:', error);
    }
  };

  const handleDeleteDomain = async (id: number) => {
    if (window.confirm('确定要删除此监控域名吗？')) {
      try {
        await monitorApi.deleteMonitoredDomain(id);
        fetchDomains();
      } catch (error) {
        console.error('Failed to delete domain:', error);
      }
    }
  };

  const handleCheckDomain = async (domain: MonitoredDomain) => {
    setLoading(true);
    try {
      const certInfo = await certificateApi.getCertificateInfo(domain.domain);
      setSelectedCert(certInfo);
      fetchDomains();
    } catch (error) {
      console.error('Failed to check domain:', error);
    }
    setLoading(false);
  };

  const formatDate = (dateStr: string) => {
    if (!dateStr) return '从未检查';
    return new Date(dateStr).toLocaleString('zh-CN');
  };

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h2 className="text-xl font-bold">批量监控域名</h2>
        <button
          onClick={() => setShowAddModal(true)}
          className="btn-primary flex items-center gap-2"
        >
          <Plus size={18} />
          添加域名
        </button>
      </div>

      {loading && domains.length === 0 ? (
        <div className="text-center py-8 text-gray-500">加载中...</div>
      ) : domains.length === 0 ? (
        <div className="card text-center py-8">
          <Clock size={48} className="mx-auto text-gray-300 mb-4" />
          <p className="text-gray-500">暂无监控域名，点击上方按钮添加</p>
        </div>
      ) : (
        <div className="card overflow-hidden">
          <table className="w-full">
            <thead className="bg-gray-50">
              <tr>
                <th className="px-4 py-3 text-left text-sm font-medium text-gray-600">域名</th>
                <th className="px-4 py-3 text-left text-sm font-medium text-gray-600">通知邮箱</th>
                <th className="px-4 py-3 text-left text-sm font-medium text-gray-600">提前提醒</th>
                <th className="px-4 py-3 text-left text-sm font-medium text-gray-600">最后检查</th>
                <th className="px-4 py-3 text-left text-sm font-medium text-gray-600">状态</th>
                <th className="px-4 py-3 text-right text-sm font-medium text-gray-600">操作</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-gray-200">
              {domains.map((domain) => (
                <tr key={domain.id} className="hover:bg-gray-50">
                  <td className="px-4 py-3 font-mono text-sm">{domain.domain}</td>
                  <td className="px-4 py-3 text-sm text-gray-600">{domain.email || '-'}</td>
                  <td className="px-4 py-3 text-sm">{domain.daysBeforeAlert} 天</td>
                  <td className="px-4 py-3 text-sm text-gray-500">{formatDate(domain.lastChecked)}</td>
                  <td className="px-4 py-3">
                    {domain.alertEnabled ? (
                      <span className="flex items-center gap-1 text-green-600">
                        <Bell size={14} /> 已启用
                      </span>
                    ) : (
                      <span className="flex items-center gap-1 text-gray-400">
                        <BellOff size={14} /> 已禁用
                      </span>
                    )}
                  </td>
                  <td className="px-4 py-3 text-right">
                    <button
                      onClick={() => handleCheckDomain(domain)}
                      className="p-2 text-blue-600 hover:bg-blue-50 rounded"
                      title="查看证书"
                    >
                      <Eye size={18} />
                    </button>
                    <button
                      onClick={() => handleCheckDomain(domain)}
                      className="p-2 text-green-600 hover:bg-green-50 rounded"
                      title="立即检查"
                    >
                      <RefreshCw size={18} />
                    </button>
                    <button
                      onClick={() => handleDeleteDomain(domain.id)}
                      className="p-2 text-red-600 hover:bg-red-50 rounded"
                      title="删除"
                    >
                      <Trash2 size={18} />
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {showAddModal && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="card w-full max-w-md mx-4">
            <h3 className="text-lg font-bold mb-4">添加监控域名</h3>
            <div className="space-y-4">
              <div>
                <label className="label">域名</label>
                <input
                  type="text"
                  value={newDomain}
                  onChange={(e) => setNewDomain(e.target.value)}
                  className="input-field"
                  placeholder="例如: example.com"
                />
              </div>
              <div>
                <label className="label">通知邮箱（可选）</label>
                <input
                  type="email"
                  value={newEmail}
                  onChange={(e) => setNewEmail(e.target.value)}
                  className="input-field"
                  placeholder="your@email.com"
                />
              </div>
              <div>
                <label className="label">提前提醒天数</label>
                <input
                  type="number"
                  value={daysBeforeAlert}
                  onChange={(e) => setDaysBeforeAlert(parseInt(e.target.value) || 30)}
                  className="input-field"
                  min="1"
                />
              </div>
              <div className="flex gap-3 pt-4">
                <button
                  onClick={() => setShowAddModal(false)}
                  className="btn-secondary flex-1"
                >
                  取消
                </button>
                <button
                  onClick={handleAddDomain}
                  className="btn-primary flex-1"
                  disabled={!newDomain.trim()}
                >
                  添加
                </button>
              </div>
            </div>
          </div>
        </div>
      )}

      {selectedCert && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 overflow-y-auto py-8">
          <div className="w-full max-w-4xl mx-4">
            <div className="card mb-4">
              <div className="flex justify-between items-center">
                <h3 className="text-lg font-bold">证书详情</h3>
                <button
                  onClick={() => setSelectedCert(null)}
                  className="btn-secondary"
                >
                  关闭
                </button>
              </div>
            </div>
            <CertificateDisplay certInfo={selectedCert} />
          </div>
        </div>
      )}
    </div>
  );
};

export default MonitorList;
