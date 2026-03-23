import React from 'react';
import { motion } from 'framer-motion';

const CapeTownSkyline = () => {
  return (
    <div className="skyline-container" style={{ position: 'relative', width: '100%', height: '400px', overflow: 'hidden', background: 'linear-gradient(to bottom, #1a1b23, #0a0b10)' }}>
      {/* Table Mountain SVG */}
      <svg
        viewBox="0 0 1440 400"
        fill="none"
        xmlns="http://www.w3.org/2000/svg"
        style={{ position: 'absolute', bottom: 0, width: '100%' }}
      >
        {/* Table Mountain */}
        <motion.path
          initial={{ y: 100, opacity: 0 }}
          animate={{ y: 0, opacity: 1 }}
          transition={{ duration: 1, ease: "easeOut" }}
          d="M0 400V320L120 280L350 180H650L850 240L1000 280L1200 320L1440 400H0Z"
          fill="var(--table-mountain-gray)"
          opacity="0.8"
        />
        {/* Lion's Head */}
        <motion.path
          initial={{ y: 120, opacity: 0 }}
          animate={{ y: 0, opacity: 1 }}
          transition={{ duration: 1.2, delay: 0.2, ease: "easeOut" }}
          d="M0 400V350L100 280L200 200L350 180L400 350L0 400Z"
          fill="var(--table-mountain-gray)"
          opacity="0.6"
        />
        {/* Ocean Waves */}
        <motion.path
          animate={{ 
            x: [0, -40, 0],
          }}
          transition={{ 
            duration: 10, 
            repeat: Infinity, 
            ease: "easeInOut" 
          }}
          d="M0 380C360 360 720 400 1080 380C1440 360 1800 400 2160 380V400H0V380Z"
          fill="var(--ocean-blue)"
          opacity="0.3"
        />
        <motion.path
          animate={{ 
            x: [0, -60, 0],
          }}
          transition={{ 
            duration: 8, 
            repeat: Infinity, 
            ease: "easeInOut",
            delay: 1
          }}
          d="M0 390C360 380 720 410 1080 390C1440 370 1800 410 2160 390V400H0V390Z"
          fill="var(--ocean-blue)"
          opacity="0.2"
        />
      </svg>
      {/* Sunset Glow */}
      <div 
        style={{ 
          position: 'absolute', 
          top: '20%', 
          left: '10%', 
          width: '300px', 
          height: '300px', 
          background: 'var(--sunset-orange)', 
          filter: 'blur(100px)', 
          opacity: 0.2,
          borderRadius: '50%'
        }} 
      />
    </div>
  );
};

export default CapeTownSkyline;
