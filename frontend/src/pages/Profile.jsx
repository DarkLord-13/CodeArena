import React, { useState, useEffect } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import api from '../api/axios'
import toast from 'react-hot-toast'
import { formatDate, getInitials } from '../utils/helpers'
import { User } from 'lucide-react'

/**
 * Profile page - displays user statistics and solved problems.
 */
const Profile = () => {
  const { username } = useParams()
  const [profile, setProfile] = useState(null)
  const [loading, setLoading] = useState(true)
  const navigate = useNavigate()

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const response = await api.get(`/api/users/profile/${username}`)
        setProfile(response.data)
      } catch (error) {
        toast.error('User not found')
        navigate('/problems')
      } finally {
        setLoading(false)
      }
    }

    fetchProfile()
  }, [username, navigate])

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-primary">
        <p className="text-text-secondary">Loading profile...</p>
      </div>
    )
  }

  if (!profile) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-primary">
        <p className="text-text-secondary">Profile not found</p>
      </div>
    )
  }

  const totalProblems = (profile.easySolved || 0) + (profile.mediumSolved || 0) + (profile.hardSolved || 0)

  return (
    <div className="min-h-screen bg-primary py-8 px-4">
      <div className="max-w-4xl mx-auto">
        {/* Header */}
        <div className="card mb-8">
          <div className="flex items-start gap-6">
            <div className="w-24 h-24 rounded-full bg-accent-orange text-white flex items-center justify-center text-3xl font-bold">
              {getInitials(profile.username)}
            </div>

            <div className="flex-1">
              <h1 className="text-3xl font-bold mb-2">{profile.username}</h1>
              <p className="text-text-secondary mb-4">{profile.email}</p>
              <div className="flex gap-4 flex-wrap">
                <div>
                  <p className="text-sm text-text-secondary">Role</p>
                  <p className="font-semibold">{profile.role}</p>
                </div>
                <div>
                  <p className="text-sm text-text-secondary">Subscription</p>
                  <p className={`font-semibold ${profile.subscription === 'PAID' ? 'text-accent-green' : ''}`}>
                    {profile.subscription}
                  </p>
                </div>
                <div>
                  <p className="text-sm text-text-secondary">Joined</p>
                  <p className="font-semibold">{formatDate(profile.createdAt)}</p>
                </div>
              </div>
            </div>
          </div>
        </div>

        {/* Stats */}
        <div className="grid grid-cols-1 md:grid-cols-4 gap-4 mb-8">
          <div className="card text-center">
            <p className="text-3xl font-bold text-accent-orange">{totalProblems}</p>
            <p className="text-text-secondary mt-2">Problems Solved</p>
          </div>
          <div className="card text-center">
            <p className="text-3xl font-bold text-green-400">{profile.easySolved || 0}</p>
            <p className="text-text-secondary mt-2">Easy</p>
          </div>
          <div className="card text-center">
            <p className="text-3xl font-bold text-orange-400">{profile.mediumSolved || 0}</p>
            <p className="text-text-secondary mt-2">Medium</p>
          </div>
          <div className="card text-center">
            <p className="text-3xl font-bold text-red-400">{profile.hardSolved || 0}</p>
            <p className="text-text-secondary mt-2">Hard</p>
          </div>
        </div>

        {/* Progress */}
        <div className="card">
          <h2 className="text-2xl font-bold mb-6">Progress Overview</h2>

          <div className="space-y-6">
            {/* Easy Progress */}
            <div>
              <div className="flex justify-between mb-2">
                <span className="text-sm font-semibold">Easy Problems</span>
                <span className="text-sm text-text-secondary">
                  {profile.easySolved || 0} solved
                </span>
              </div>
              <div className="w-full bg-bg-tertiary rounded-full h-2">
                <div
                  className="bg-green-500 h-2 rounded-full"
                  style={{ width: `${((profile.easySolved || 0) / 8) * 100}%` }}
                ></div>
              </div>
            </div>

            {/* Medium Progress */}
            <div>
              <div className="flex justify-between mb-2">
                <span className="text-sm font-semibold">Medium Problems</span>
                <span className="text-sm text-text-secondary">
                  {profile.mediumSolved || 0} solved
                </span>
              </div>
              <div className="w-full bg-bg-tertiary rounded-full h-2">
                <div
                  className="bg-orange-500 h-2 rounded-full"
                  style={{ width: `${((profile.mediumSolved || 0) / 8) * 100}%` }}
                ></div>
              </div>
            </div>

            {/* Hard Progress */}
            <div>
              <div className="flex justify-between mb-2">
                <span className="text-sm font-semibold">Hard Problems</span>
                <span className="text-sm text-text-secondary">
                  {profile.hardSolved || 0} solved
                </span>
              </div>
              <div className="w-full bg-bg-tertiary rounded-full h-2">
                <div
                  className="bg-red-500 h-2 rounded-full"
                  style={{ width: `${((profile.hardSolved || 0) / 4) * 100}%` }}
                ></div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}

export default Profile

