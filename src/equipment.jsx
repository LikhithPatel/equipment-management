import { useState } from "react"

export default function EquipmentForm({ onSubmit, initialData, error }) {

  const [form, setForm] = useState(
    initialData || {
      name: "",
      status: "ACTIVE",
      lastCleanedDate: ""
    }
  )

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value })
  }

  const handleSubmit = (e) => {
    e.preventDefault()
    onSubmit(form)
  }

  return (
    <form onSubmit={handleSubmit} className="bg-white p-6 rounded-2xl shadow-md space-y-4">

      <h2 className="text-xl font-semibold text-gray-700">
        {initialData ? "Edit Equipment" : "Add Equipment"}
      </h2>

      {error && (
        <div className="bg-red-100 text-red-600 p-2 rounded">
          {error}
        </div>
      )}

      <input
        name="name"
        placeholder="Equipment Name"
        value={form.name}
        onChange={handleChange}
        className="w-full border rounded-lg p-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
        required
      />

      <select
        name="status"
        value={form.status}
        onChange={handleChange}
        className="w-full border rounded-lg p-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
      >
        <option value="ACTIVE">Active</option>
        <option value="INACTIVE">Inactive</option>
        <option value="UNDER_MAINTENANCE">Under Maintenance</option>
      </select>

      <input
        type="date"
        name="lastCleanedDate"
        value={form.lastCleanedDate}
        onChange={handleChange}
        className="w-full border rounded-lg p-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
        required
      />

      <button
        type="submit"
        className="w-full bg-blue-500 text-white py-2 rounded-lg hover:bg-blue-600 transition"
      >
        Save
      </button>
    </form>
  )
}

