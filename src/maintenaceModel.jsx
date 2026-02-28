export default function MaintenanceModal({ logs, onClose }) {

  return (
    <div className="fixed inset-0 bg-black bg-opacity-40 flex justify-center items-center">

      <div className="bg-white w-96 p-6 rounded-2xl shadow-lg">

        <h2 className="text-lg font-semibold mb-4">
          Maintenance History
        </h2>

        <div className="max-h-60 overflow-y-auto space-y-2">
          {logs.map(log => (
            <div key={log.id} className="border p-2 rounded">
              <p className="text-sm font-medium">{log.maintenanceDate}</p>
              <p className="text-sm text-gray-600">{log.notes}</p>
              <p className="text-xs text-gray-400">By: {log.performedBy}</p>
            </div>
          ))}
        </div>

        <button
          onClick={onClose}
          className="mt-4 w-full bg-gray-600 text-white py-2 rounded hover:bg-gray-700"
        >
          Close
        </button>

      </div>
    </div>
  )
}

