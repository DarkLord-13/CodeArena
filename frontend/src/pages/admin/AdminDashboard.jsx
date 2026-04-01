import React, { useState } from 'react'
import { Settings, BookOpen, Users } from 'lucide-react'
import ManageUsers from './ManageUsers'
import AddProblem from './AddProblem'

/**
 * AdminDashboard - main admin panel with tabs for different management areas.
 */
const AdminDashboard = () => {
  const [activeTab, setActiveTab] = useState('users')

  return (
    <div className="min-h-screen bg-primary py-8 px-4">
      <div className="max-w-7xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">Admin Dashboard</h1>

        {/* Tabs */}
        <div className="flex gap-4 mb-8 border-b border-bg-elevated overflow-x-auto">
          <button
            onClick={() => setActiveTab('users')}
            className={`pb-3 px-4 font-semibold whitespace-nowrap border-b-2 transition-colors ${
              activeTab === 'users'
                ? 'border-accent-orange text-primary'
                : 'border-transparent text-text-secondary hover:text-primary'
            }`}
          >
            <Users size={18} className="inline mr-2" />
            Manage Users
          </button>
          <button
            onClick={() => setActiveTab('problems')}
            className={`pb-3 px-4 font-semibold whitespace-nowrap border-b-2 transition-colors ${
              activeTab === 'problems'
                ? 'border-accent-orange text-primary'
                : 'border-transparent text-text-secondary hover:text-primary'
            }`}
          >
            <BookOpen size={18} className="inline mr-2" />
            Add Problem
          </button>
        </div>

        {/* Tab Content */}
        <div>
          {activeTab === 'users' && <ManageUsers />}
          {activeTab === 'problems' && <AddProblem />}
        </div>
      </div>
    </div>
  )
}

export default AdminDashboard

