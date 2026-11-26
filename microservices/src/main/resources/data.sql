-- Insert demo users
INSERT INTO PROJ_USERS (username, email)
VALUES
    ('jdoe', 'jdoe@example.com'),
    ('asmith', 'asmith@example.com'),
    ('developer', 'developer@example.com')
ON CONFLICT (username) DO NOTHING;


-- Insert demo projects
INSERT INTO PROJ_PROJECTS (project_name, description, user_id)
VALUES
    (
        'Portfolio Website',
        'Personal portfolio application',
        (SELECT user_id FROM PROJ_USERS WHERE username = 'jdoe')
    ),
    (
        'Task Manager',
        'Task management application',
        (SELECT user_id FROM PROJ_USERS WHERE username = 'jdoe')
    ),
    (
        'Inventory System',
        'Inventory tracking application',
        (SELECT user_id FROM PROJ_USERS WHERE username = 'asmith')
    )
ON CONFLICT(project_name) DO NOTHING;


-- Insert demo tasks
INSERT INTO PROJ_TASKS (task_name, status, project_id)
VALUES
    (
        'Design Homepage',
        'IN_PROGRESS',
        (SELECT project_id FROM PROJ_PROJECTS WHERE project_name = 'Portfolio Website')
    ),
    (
        'Implement Authentication',
        'PENDING',
        (SELECT project_id FROM PROJ_PROJECTS WHERE project_name = 'Task Manager')
    ),
    (
        'Set Up Database',
        'COMPLETED',
        (SELECT project_id FROM PROJ_PROJECTS WHERE project_name = 'Inventory System')
    )
ON CONFLICT DO NOTHING;
