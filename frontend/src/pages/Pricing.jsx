import React from 'react'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import { Check } from 'lucide-react'
import toast from 'react-hot-toast'

/**
 * Pricing page - shows FREE vs PAID subscription options.
 */
const Pricing = () => {
  const { isAuthenticated, user } = useAuth()
  const navigate = useNavigate()

  const handleUpgrade = () => {
    if (!isAuthenticated) {
      navigate('/login')
      return
    }
    toast.error('Contact an admin to upgrade your subscription')
  }

  const features = {
    free: [
      'Access to all 20 problems',
      'Code execution in 4 languages',
      'Real-time test case feedback',
      'Submission history',
      'Public user profiles',
    ],
    paid: [
      'All FREE features',
      'AI-powered problem explanations',
      'Solution hints and approaches',
      'Priority support',
      'Ad-free experience',
      'Custom coding challenges',
    ],
  }

  return (
    <div className="min-h-screen bg-primary py-16 px-4">
      <div className="max-w-6xl mx-auto">
        <h1 className="text-4xl font-bold text-center mb-4">Simple, Transparent Pricing</h1>
        <p className="text-center text-text-secondary mb-12 max-w-2xl mx-auto">
          Choose the plan that's right for you. Upgrade anytime to unlock AI explanations and more.
        </p>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-8 max-w-4xl mx-auto">
          {/* FREE Plan */}
          <div className={`card relative ${
            user?.subscription === 'FREE' ? 'ring-2 ring-accent-green' : ''
          }`}>
            {user?.subscription === 'FREE' && (
              <div className="absolute top-4 right-4 bg-accent-green text-white px-3 py-1 rounded text-sm font-semibold">
                Current Plan
              </div>
            )}

            <h2 className="text-2xl font-bold mb-2">FREE</h2>
            <p className="text-4xl font-bold text-accent-green mb-6">$0<span className="text-lg text-text-secondary">/month</span></p>

            <button
              disabled={user?.subscription === 'FREE'}
              className="w-full btn btn-secondary mb-8 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {user?.subscription === 'FREE' ? 'Current Plan' : 'Get Started'}
            </button>

            <div className="space-y-3">
              {features.free.map((feature, idx) => (
                <div key={idx} className="flex items-start gap-3">
                  <Check size={20} className="text-accent-green mt-0.5 flex-shrink-0" />
                  <span className="text-text-secondary">{feature}</span>
                </div>
              ))}
            </div>
          </div>

          {/* PAID Plan */}
          <div className={`card relative border-2 ${
            user?.subscription === 'PAID' ? 'border-accent-orange ring-2 ring-accent-orange' : 'border-accent-orange border-opacity-30'
          }`}>
            {user?.subscription === 'PAID' && (
              <div className="absolute top-4 right-4 bg-accent-orange text-white px-3 py-1 rounded text-sm font-semibold">
                Current Plan
              </div>
            )}

            <div className="mb-2 flex items-center justify-between">
              <h2 className="text-2xl font-bold">PREMIUM</h2>
              <span className="badge bg-accent-orange text-white text-xs">Most Popular</span>
            </div>
            <p className="text-4xl font-bold text-accent-orange mb-6">$9.99<span className="text-lg text-text-secondary">/month</span></p>

            <button
              onClick={handleUpgrade}
              disabled={user?.subscription === 'PAID'}
              className={`w-full btn ${
                user?.subscription === 'PAID'
                  ? 'btn-secondary disabled:opacity-50 disabled:cursor-not-allowed'
                  : 'btn-primary'
              } mb-8`}
            >
              {user?.subscription === 'PAID' ? 'Current Plan' : 'Upgrade Now'}
            </button>

            <div className="space-y-3">
              {features.paid.map((feature, idx) => (
                <div key={idx} className="flex items-start gap-3">
                  <Check size={20} className="text-accent-orange mt-0.5 flex-shrink-0" />
                  <span className="text-text-secondary">{feature}</span>
                </div>
              ))}
            </div>
          </div>
        </div>

        <div className="mt-16 p-6 bg-secondary rounded-lg text-center max-w-2xl mx-auto">
          <p className="text-text-secondary mb-2">Need more info?</p>
          <p className="text-sm text-text-muted">
            Contact support@codearena.com for enterprise plans and custom solutions.
          </p>
        </div>
      </div>
    </div>
  )
}

export default Pricing

