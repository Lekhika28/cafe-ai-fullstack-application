import React from 'react';
import { Paper, Box, Typography, TextField, Grid } from '@mui/material';
import { SmartToy } from '@mui/icons-material';

const AIRecommendation = ({ recommendation, mood, time, onMoodChange, onTimeChange }) => {
    if (!recommendation) return null;

    return (
        <Paper
            elevation={3}
            sx={{
                p: 3,
                mb: 4,
                background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
                color: 'white'
            }}
        >
            <Box display="flex" alignItems="center" mb={2}>
                <SmartToy sx={{ fontSize: 40, mr: 2 }} />
                <Typography variant="h5">AI Barista Recommends</Typography>
            </Box>

            <Grid container spacing={2}>
                <Grid item xs={12} md={6}>
                    <Typography variant="h6">{recommendation.drink}</Typography>
                    <Typography variant="body2">{recommendation.reason}</Typography>
                    <Typography variant="caption">Confidence: {recommendation.confidence}%</Typography>
                </Grid>

                <Grid item xs={12} md={6}>
                    <Box display="flex" gap={2}>
                        <TextField
                            select
                            label="Mood"
                            value={mood}
                            onChange={onMoodChange}
                            SelectProps={{ native: true }}
                            size="small"
                            sx={{
                                bgcolor: 'rgba(255,255,255,0.1)',
                                '& .MuiInputBase-root': { color: 'white' },
                                '& .MuiInputLabel-root': { color: 'rgba(255,255,255,0.7)' }
                            }}
                        >
                            <option value="ENERGETIC">Energetic</option>
                            <option value="RELAXED">Relaxed</option>
                            <option value="SOCIAL">Social</option>
                            <option value="TIRED">Tired</option>
                        </TextField>

                        <TextField
                            select
                            label="Time"
                            value={time}
                            onChange={onTimeChange}
                            SelectProps={{ native: true }}
                            size="small"
                            sx={{
                                bgcolor: 'rgba(255,255,255,0.1)',
                                '& .MuiInputBase-root': { color: 'white' },
                                '& .MuiInputLabel-root': { color: 'rgba(255,255,255,0.7)' }
                            }}
                        >
                            <option value="MORNING">Morning</option>
                            <option value="AFTERNOON">Afternoon</option>
                            <option value="EVENING">Evening</option>
                            <option value="NIGHT">Night</option>
                        </TextField>
                    </Box>
                </Grid>
            </Grid>
        </Paper>
    );
};

export default AIRecommendation;