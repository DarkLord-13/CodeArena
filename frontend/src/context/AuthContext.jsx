import React, { createContext, useState, useCallback, useEffect } from 'react'
import api from '../api/axios'

/**
 * AuthContext provides global authentication state management.
 * Stores user info, tokens, and authentication methods.
 * Exposes: user, isAuthenticated, isLoading, login, logout, signup
 */
export const AuthContext = createContext()

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null)
  const [isAuthenticated, setIsAuthenticated] = useState(false)
  const [isLoading, setIsLoading] = useState(true)

  // Check if user is already logged in on mount
  useEffect(() => {
    const token = localStorage.getItem('accessToken')
    if (token) {
      // Verify token is valid by calling /api/users/me
      api.get('/api/users/me')
        .then((response) => {
          setUser(response.data)
          setIsAuthenticated(true)
        })
        .catch(() => {
          // Token invalid, clear storage
          localStorage.removeItem('accessToken')
          localStorage.removeItem('refreshToken')
          setIsAuthenticated(false)
        })
        .finally(() => setIsLoading(false))
    } else {
      setIsLoading(false)
    }
  }, [])

  /**
   * Login with email/username and password.
   */
  const login = useCallback(async (emailOrUsername, password) => {
    try {
      const response = await api.post('/api/auth/login', {
        emailOrUsername,
        password,
      })

      const { accessToken, refreshToken, ...userData } = response.data

      // Store tokens
      localStorage.setItem('accessToken', accessToken)
      localStorage.setItem('refreshToken', refreshToken)

      // Update auth state
      setUser(userData)
      setIsAuthenticated(true)

      return userData
    } catch (error) {
      throw error
    }
  }, [])

  /**
   * Register a new user.
   */
  const signup = useCallback(async (username, email, password, confirmPassword) => {
    try {
      const response = await api.post('/api/auth/signup', {
        username,
        email,
        password,
        confirmPassword,
      })

      const { accessToken, refreshToken, ...userData } = response.data

      // Store tokens
      localStorage.setItem('accessToken', accessToken)
      localStorage.setItem('refreshToken', refreshToken)

      // Update auth state
      setUser(userData)
      setIsAuthenticated(true)

      return userData
    } catch (error) {
      throw error
    }
  }, [])

  /**
   * Logout user and clear authentication state.
   */
  const logout = useCallback(() => {
    // Clear storage
    localStorage.removeItem('accessToken')
    localStorage.removeItem('refreshToken')

    // Clear auth state
    setUser(null)
    setIsAuthenticated(false)
  }, [])

  const value = {
    user,
    isAuthenticated,
    isLoading,
    login,
    signup,
    logout,
  }

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

/**
 * Hook to access authentication context.
 */
export const useAuth = () => {
  const context = React.useContext(AuthContext)
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider')
  }
  return context
}

