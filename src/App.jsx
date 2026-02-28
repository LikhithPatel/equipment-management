import { useEffect, useState } from "react"
import API from "./api"
import EquipmentForm from "./equipment"
import EquipmentTable from "./Table"
import MaintenanceModal from "./maintenaceModel"

function App() {

  const [equipment, setEquipment] = useState([])
  const [selected, setSelected] = useState(null)
  const [logs, setLogs] = useState([])
  const [showModal, setShowModal] = useState(false)
  const [error, setError] = useState("")

  const fetchEquipment = async () => {
    const res = await API.get("/equipment")
    setEquipment(res.data)
  }

  useEffect(() => {
    fetchEquipment()
  }, [])

  const handleSubmit = async (data) => {
    try {
      if (selected) {
        await API.put(`/equipment/${selected.id}`, data)
      } else {
        await API.post("/equipment", data)
      }
      setSelected(null)
      setError("")
      fetchEquipment()
    } catch (err) {
      setError(err.response?.data?.message || "Error occurred")
    }
  }

  const handleDelete = async (id) => {
    await API.delete(`/equipment/${id}`)
    fetchEquipment()
  }

  const handleHistory = async (id) => {
    const res = await API.get(`/equipment/${id}/maintenance`)
    setLogs(res.data)
    setShowModal(true)
  }

  return (
    <div className="min-h-screen bg-gray-100 p-8">

      <div className="max-w-4xl mx-auto">

        <EquipmentForm
          onSubmit={handleSubmit}
          initialData={selected}
          error={error}
        />

        <EquipmentTable
          equipment={equipment}
          onEdit={setSelected}
          onDelete={handleDelete}
          onHistory={handleHistory}
        />

        {showModal && (
          <MaintenanceModal
            logs={logs}
            onClose={() => setShowModal(false)}
          />
        )}

      </div>
    </div>
  )
}

export default App

