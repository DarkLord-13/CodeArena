import React, { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import toast from 'react-hot-toast'
import { getErrorMessage } from '../utils/helpers'

/**
 * Login page for user authentication.
 */
const Login = () => {
  const [formData, setFormData] = useState({
    emailOrUsername: '',
    password: '',
  })
  const [isLoading, setIsLoading] = useState(false)
  const { login } = useAuth()
  const navigate = useNavigate()

  const handleChange = (e) => {
    const { name, value } = e.target
    setFormData((prev) => ({ ...prev, [name]: value }))
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setIsLoading(true)

    try {
      await login(formData.emailOrUsername, formData.password)
      toast.success('Login successful!')
      navigate('/problems')
    } catch (error) {
      toast.error(getErrorMessage(error))
    } finally {
      setIsLoading(false)
    }
  }

  // Demo credentials for testing
  const fillDemoCredentials = (type) => {
    if (type === 'admin') {
      setFormData({
        emailOrUsername: 'admin@codearena.com',
        password: 'Admin@1234',
      })
    } else if (type === 'paid') {
      setFormData({
        emailOrUsername: 'paid@codearena.com',
        password: 'Paid@1234',
      })
    } else if (type === 'free') {
      setFormData({
        emailOrUsername: 'free@codearena.com',
        password: 'Free@1234',
      })
    }
  }

  return (
    <div className="min-h-screen flex items-center justify-center px-4 py-20 bg-primary">
      <div className="w-full max-w-md">
        <div className="card">
          <h1 className="text-3xl font-bold mb-6 text-center">Login</h1>

          <form onSubmit={handleSubmit} className="space-y-4">
            <div>
              <label className="block text-sm font-medium mb-2">
                Email or Username
              </label>
              <input
                type="text"
                name="emailOrUsername"
                value={formData.emailOrUsername}
                onChange={handleChange}
                placeholder="admin@codearena.com"
                required
              />
            </div>

            <div>
              <label className="block text-sm font-medium mb-2">
                Password
              </label>
              <input
                type="password"
                name="password"
                value={formData.password}
                onChange={handleChange}
                placeholder="Enter password"
                required
              />
            </div>

            <button
              type="submit"
              disabled={isLoading}
              className="w-full btn btn-primary py-2 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {isLoading ? 'Logging in...' : 'Login'}
            </button>
          </form>

          <div className="mt-6 pt-6 border-t border-bg-elevated">
            <p className="text-sm text-text-secondary text-center mb-3">
              Demo Credentials
            </p>
            <div className="space-y-2">
              <button
                onClick={() => fillDemoCredentials('admin')}
                className="w-full btn btn-secondary text-sm py-1"
              >
                Admin Demo
              </button>
              <button
                onClick={() => fillDemoCredentials('paid')}
                className="w-full btn btn-secondary text-sm py-1"
              >
                Paid User Demo
              </button>
              <button
                onClick={() => fillDemoCredentials('free')}
                className="w-full btn btn-secondary text-sm py-1"
              >
                Free User Demo
              </button>
            </div>
          </div>

          <div className="mt-4 text-center">
            <p className="text-text-secondary">
              Don't have an account?{' '}
              <Link to="/signup" className="text-accent-orange hover:underline">
                Sign up
              </Link>
            </p>
          </div>
        </div>
      </div>
    </div>
  )
}

export default Login

