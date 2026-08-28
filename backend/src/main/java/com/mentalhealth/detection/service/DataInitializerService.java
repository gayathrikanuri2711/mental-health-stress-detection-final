package com.mentalhealth.detection.service;

import com.mentalhealth.detection.entity.CopingStrategy;
import com.mentalhealth.detection.entity.User;
import com.mentalhealth.detection.repository.CopingStrategyRepository;
import com.mentalhealth.detection.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class DataInitializerService implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(DataInitializerService.class);

    @Autowired
    private CopingStrategyRepository strategyRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        seedCopingStrategies();
        seedDemoUserIfMissing();
    }

    private void seedCopingStrategies() {
        if (strategyRepository.count() > 0) {
            return;
        }

        logger.info("Seeding evidence-based coping strategies into database...");

        List<CopingStrategy> strategies = Arrays.asList(
                // 1. 4-7-8 Breathing
                CopingStrategy.builder()
                        .title("4-7-8 Parasympathetic Breathing")
                        .category("BREATHING")
                        .targetStressLevel("HIGH")
                        .durationMinutes(3)
                        .description("A clinically backed breathing pattern that stimulates the vagus nerve and activates the parasympathetic nervous system within 3 minutes.")
                        .instructions("Inhale deeply through your nose for 4 seconds. Hold your breath gently for 7 seconds. Exhale completely through your mouth making a whoosh sound for 8 seconds. Repeat for 4 cycles.")
                        .iconName("Wind")
                        .colorScheme("emerald")
                        .isInteractive(true)
                        .interactiveToolType("BREATHING_478")
                        .build(),

                // 2. 5-4-3-2-1 Sensory Grounding
                CopingStrategy.builder()
                        .title("5-4-3-2-1 Sensory Grounding")
                        .category("GROUNDING")
                        .targetStressLevel("HIGH")
                        .durationMinutes(5)
                        .description("An evidence-based cognitive technique that anchors your awareness into the immediate physical environment, reducing acute anxiety and racing thoughts.")
                        .instructions("Acknowledge 5 things you can see around you. Touch 4 things you can physically feel. Listen for 3 distinct sounds. Identify 2 things you can smell. Notice 1 thing you can taste.")
                        .iconName("Eye")
                        .colorScheme("indigo")
                        .isInteractive(true)
                        .interactiveToolType("GROUNDING_54321")
                        .build(),

                // 3. Ambient Soothing Soundscapes
                CopingStrategy.builder()
                        .title("Mindful Nature Soundscape")
                        .category("MINDFULNESS")
                        .targetStressLevel("MODERATE")
                        .durationMinutes(10)
                        .description("Immersive, procedurally synthesized acoustic landscapes designed to reduce cortical arousal and induce theta-band brainwave relaxation.")
                        .instructions("Put on comfortable headphones. Select your preferred soundscape (Rainfall, Ocean Waves, Whispering Forest, or White Noise). Close your eyes and breathe rhythmically.")
                        .iconName("Volume2")
                        .colorScheme("teal")
                        .isInteractive(true)
                        .interactiveToolType("SOUNDSCAPE")
                        .build(),

                // 4. Box Breathing Pacing
                CopingStrategy.builder()
                        .title("Box Breathing (Square Rhythm)")
                        .category("BREATHING")
                        .targetStressLevel("MODERATE")
                        .durationMinutes(4)
                        .description("Used by elite responders and clinicians to regain immediate cognitive clarity and lower resting heart rate during stressful tasks.")
                        .instructions("Inhale for 4 seconds, hold full for 4 seconds, exhale for 4 seconds, hold empty for 4 seconds. Complete 5 consecutive cycles.")
                        .iconName("Square")
                        .colorScheme("cyan")
                        .isInteractive(true)
                        .interactiveToolType("BREATHING_478")
                        .build(),

                // 5. Emergency SOS Crisis Support
                CopingStrategy.builder()
                        .title("Immediate Crisis Support & Helplines")
                        .category("CRISIS")
                        .targetStressLevel("SEVERE")
                        .durationMinutes(1)
                        .description("Direct one-touch access to certified crisis lifelines, text counseling support, and emergency emotional de-escalation resources.")
                        .instructions("If you are feeling in extreme distress or unsafe, please connect immediately with a trained counselor. Support is confidential, free, and available 24/7.")
                        .iconName("LifeBuoy")
                        .colorScheme("rose")
                        .isInteractive(true)
                        .interactiveToolType("EMERGENCY_SOS")
                        .build(),

                // 6. Progressive Muscle Relaxation
                CopingStrategy.builder()
                        .title("Progressive Muscle Relaxation (PMR)")
                        .category("PHYSICAL")
                        .targetStressLevel("HIGH")
                        .durationMinutes(8)
                        .description("Systematic tensing and releasing of major muscle groups to dissolve somatic stress and bodily tightness.")
                        .instructions("Start from your toes: clench tightly for 5 seconds, then consciously release. Move upwards through calves, thighs, abdomen, chest, shoulders, and facial muscles.")
                        .iconName("Smile")
                        .colorScheme("amber")
                        .isInteractive(false)
                        .build(),

                // 7. Gratitude Journaling
                CopingStrategy.builder()
                        .title("3-Item Gratitude Reflection")
                        .category("COGNITIVE")
                        .targetStressLevel("LOW")
                        .durationMinutes(4)
                        .description("Rewires neuroplastic attention towards safety, resilience, and appreciation to cement long-term emotional well-being.")
                        .instructions("Write down 3 specific things you appreciated today, no matter how small. Note why each item brought you a feeling of warmth or comfort.")
                        .iconName("BookOpen")
                        .colorScheme("violet")
                        .isInteractive(false)
                        .build()
        );

        strategyRepository.saveAll(strategies);
        logger.info("Seeded {} coping strategies successfully.", strategies.size());
    }

    private void seedDemoUserIfMissing() {
        if (!userRepository.existsByUsername("alex")) {
            User demo = User.builder()
                    .username("alex")
                    .email("alex@mentalhealth.io")
                    .password(encoder.encode("password123"))
                    .fullName("Alex Morgan")
                    .streakCount(5)
                    .hasCompletedBaseline(true)
                    .baselineStressScore(32.5)
                    .baselineCategory("LOW")
                    .roles(Collections.singleton("ROLE_USER"))
                    .build();
            userRepository.save(demo);
            logger.info("Seeded demo user 'alex' (password: password123)");
        }
    }
}
