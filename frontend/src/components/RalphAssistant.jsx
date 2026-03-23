import React, { useState, useEffect } from 'react';
import { motion, AnimatePresence } from 'framer-motion';

const RalphAssistant = ({ message }) => {
  const [isVisible, setIsVisible] = useState(true);

  useEffect(() => {
    if (message) {
      setIsVisible(true);
    }
  }, [message]);

  return (
    <div className="ralph-container">
      <AnimatePresence>
        {isVisible && message && (
          <motion.div
            initial={{ opacity: 0, y: 10, scale: 0.8 }}
            animate={{ opacity: 1, y: 0, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            className="ralph-tooltip glass"
          >
            <p>{message}</p>
          </motion.div>
        )}
      </AnimatePresence>
      <motion.div
        whileHover={{ scale: 1.1 }}
        whileTap={{ scale: 0.9 }}
        onClick={() => setIsVisible(!isVisible)}
        className="ralph-avatar"
      >
        {/* Ralph Wiggum SVG Icon (Simplified) */}
        <svg
          width="64"
          height="64"
          viewBox="0 0 64 64"
          fill="none"
          xmlns="http://www.w3.org/2000/svg"
        >
          <circle cx="32" cy="32" r="30" fill="#FFE4B5" stroke="#4A4A4A" strokeWidth="2" />
          <circle cx="22" cy="28" r="4" fill="white" stroke="#000" strokeWidth="1" />
          <circle cx="42" cy="28" r="4" fill="white" stroke="#000" strokeWidth="1" />
          <circle cx="22" cy="28" r="1.5" fill="black" />
          <circle cx="42" cy="28" r="1.5" fill="black" />
          <path
            d="M24 44C24 44 28 48 32 48C36 48 40 44 40 44"
            stroke="#000"
            strokeWidth="2"
            strokeLinecap="round"
          />
          <path
            d="M32 10C32 10 28 4 20 6C12 8 10 16 10 16"
            stroke="#4A4A4A"
            strokeWidth="2"
            strokeLinecap="round"
          />
        </svg>
      </motion.div>
    </div>
  );
};

export default RalphAssistant;
