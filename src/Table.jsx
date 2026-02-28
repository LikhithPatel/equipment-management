export default function EquipmentTable({ equipment, onEdit, onDelete, onHistory }) {

  return (
    <div className="bg-white shadow rounded-2xl p-4 mt-6">
      <table className="w-full border-collapse">
        <thead>
          <tr className="bg-gray-100 text-left">
            <th className="p-3">Name</th>
            <th className="p-3">Status</th>
            <th className="p-3">Last Cleaned</th>
            <th className="p-3">Actions</th>
          </tr>
        </thead>
        <tbody>
          {equipment.map(eq => (
            <tr key={eq.id} className="border-t">
              <td className="p-3">{eq.name}</td>
              <td className="p-3">{eq.status}</td>
              <td className="p-3">{eq.lastCleanedDate}</td>
              <td className="p-3 space-x-2">
                <button
                  onClick={() => onEdit(eq)}
                  className="bg-yellow-400 px-3 py-1 rounded text-white hover:bg-yellow-500"
                >
                  Edit
                </button>

                <button
                  onClick={() => onDelete(eq.id)}
                  className="bg-red-500 px-3 py-1 rounded text-white hover:bg-red-600"
                >
                  Delete
                </button>

                <button
                  onClick={() => onHistory(eq.id)}
                  className="bg-green-500 px-3 py-1 rounded text-white hover:bg-green-600"
                >
                  History
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}


