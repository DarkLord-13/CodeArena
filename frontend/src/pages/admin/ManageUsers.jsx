import React, { useState, useEffect } from 'react'
import api from '../../api/axios'
import toast from 'react-hot-toast'
import { Shield, Gift } from 'lucide-react'

/**
 * ManageUsers component - admin interface for user management.
 */
const ManageUsers = () => {
  const [users, setUsers] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    fetchUsers()
  }, [])

  const fetchUsers = async () => {
    setLoading(true)
    try {
      const response = await api.get('/api/admin/users')
      setUsers(response.data)
    } catch (error) {
      toast.error('Failed to load users')
    } finally {
      setLoading(false)
    }
  }

  const toggleSubscription = async (userId) => {
    try {
      await api.put(`/api/admin/users/${userId}/subscription`)
      toast.success('Subscription updated')
      fetchUsers()
    } catch (error) {
      toast.error('Failed to update subscription')
    }
  }

  const toggleRole = async (userId) => {
    try {
      await api.put(`/api/admin/users/${userId}/role`)
      toast.success('Role updated')
      fetchUsers()
    } catch (error) {
      toast.error('Failed to update role')
    }
  }

  if (loading) {
    return <div className="text-center text-text-secondary">Loading users...</div>
  }

  return (
    <div>
      <div className="overflow-x-auto">
        <table className="w-full">
          <thead>
            <tr className="border-b border-bg-elevated">
              <th className="text-left py-4 px-4 text-text-secondary font-semibold">Username</th>
              <th className="text-left py-4 px-4 text-text-secondary font-semibold">Email</th>
              <th className="text-left py-4 px-4 text-text-secondary font-semibold">Role</th>
              <th className="text-left py-4 px-4 text-text-secondary font-semibold">Subscription</th>
              <th className="text-left py-4 px-4 text-text-secondary font-semibold">Actions</th>
            </tr>
          </thead>
          <tbody>
            {users.map((user) => (
              <tr key={user.id} className="border-b border-bg-elevated hover:bg-bg-tertiary">
                <td className="py-4 px-4">{user.username}</td>
                <td className="py-4 px-4 text-text-secondary">{user.email}</td>
                <td className="py-4 px-4">
                  <span className="badge badge-secondary">{user.role}</span>
                </td>
                <td className="py-4 px-4">
                  <span className={`badge ${
                    user.subscription === 'PAID'
                      ? 'bg-green-900 text-green-200'
                      : 'bg-gray-900 text-gray-200'
                  }`}>
                    {user.subscription}
                  </span>
                </td>
                <td className="py-4 px-4">
                  <div className="flex gap-2">
                    <button
                      onClick={() => toggleRole(user.id)}
                      className="btn btn-secondary text-sm py-1 px-2 flex items-center gap-1"
                    >
                      <Shield size={14} />
                      Role
                    </button>
                    <button
                      onClick={() => toggleSubscription(user.id)}
                      className="btn btn-secondary text-sm py-1 px-2 flex items-center gap-1"
                    >
                      <Gift size={14} />
                      Sub
                    </button>
                  </div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {users.length === 0 && (
        <div className="text-center py-12 text-text-secondary">
          No users found
        </div>
      )}
    </div>
  )
}

export default ManageUsers

